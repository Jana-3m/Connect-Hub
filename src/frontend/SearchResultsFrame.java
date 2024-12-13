/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend;

import connect_hub.AcceptRequest;
import connect_hub.BlockUser;
import connect_hub.GetFriendsList;
import connect_hub.GetMemberRole;
import connect_hub.GetRequests;
import connect_hub.GetUsersList;
import connect_hub.Group;
import connect_hub.GroupManager;
import connect_hub.GroupRequestsManager;
import connect_hub.GroupSearch;
import connect_hub.Member;
import connect_hub.MemberManager;
import connect_hub.NotificationFactory;
import connect_hub.Post;
import connect_hub.PostManager;
import connect_hub.RemoveFromFriends;
import connect_hub.SendRequest;
import connect_hub.User;
import connect_hub.UserManager;
import connect_hub.UserSearch;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class SearchResultsFrame extends javax.swing.JFrame {
private UserManager userManager;
private GroupManager gManager;
    private int id;
    static PostManager postManager;
    static ArrayList<Post> allposts;
    static Post post;
    static int userId;
    static ArrayList<User> users;
    private String searched; 
    private MemberManager memberManager;
    private GroupRequestsManager requestManager;
    private GetMemberRole memberRole; 
    private int postCounter;
  // private Member member;
   NotificationFactory nf;

    public SearchResultsFrame(UserManager userManager, int userId, String username, GroupManager gManager,int postCounter) {
        this.userManager = userManager; // Initialize UserManager
        this.gManager=gManager;
        this.users = users;
        this.post = post;
        this.postManager = new PostManager("posts.json");
        this.id = userId;
        this.postCounter=postCounter;
        this.searched = username;  //username or group name
       memberRole=new GetMemberRole();
        requestManager=new GroupRequestsManager(gManager,memberRole,userManager,this);
        //member=new Member();
        memberManager=new MemberManager(gManager,this);
        initComponents(); // Initialize UI components
        
     groupResults.setLayout(new BoxLayout(groupResults, BoxLayout.Y_AXIS));
     groupResults.removeAll();
        
     userLabel.setFont(new Font("Arial", Font.BOLD, 16));
     groupLabel.setFont(new Font("Arial", Font.BOLD, 16));
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

        GroupSearch gSearch=new GroupSearch(gManager);
        ArrayList<Group> groupResults=gSearch.search(username);
        displayGroupResults(groupResults,userId);
        
        UserSearch search = new UserSearch(this.userManager);
        JSONArray results = search.searchUsersByUsername(username, id);

        // Add all user data to the table, including a hidden userId column
        Object[] rowData = new Object[5]; // Add a hidden column for userId
        for (int i = 0; i < results.length(); i++) {
            JSONObject user = results.getJSONObject(i);
            
            rowData[0] = user.getString("username"); // Username
            rowData[1] = user.getString("dateOfBirth"); // Date of Birth
            rowData[2] = user.getString("status");   // Status
            rowData[3] = user.getString("friendStatus"); // Friend Status
            rowData[4] = user.getInt("userId");       // Hidden column for userId
            System.out.println(rowData[0]+""+rowData[1]+""+rowData[2]+""+rowData[3]+""+rowData[4]);
            model.addRow(rowData); // Add the row to the table
        }
        jTable1.getColumnModel().getColumn(4).setMinWidth(0);
        jTable1.getColumnModel().getColumn(4).setMaxWidth(0);
        jTable1.getColumnModel().getColumn(4).setWidth(0);
    }
     
    
    
    public void displayGroupResults(ArrayList<Group> results,int userId)
    {
       
        for(int i=0 ; i<results.size() ; i++)
        {
          final Group currentGroup = results.get(i); 
          JPanel groupPanel = new JPanel();
         groupPanel.setLayout(new FlowLayout(FlowLayout.LEFT)); 
         JLabel nameLabel = new JLabel(results.get(i).getName());  //adding label for group name
         nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
         
       
         groupPanel.add(nameLabel);
         Member member=memberManager.getMemberById(userId, results.get(i));
        
        if(results.get(i).getMembers().contains(member))      //button options if the user is a member
        {
            int flag=0;
         JButton leaveButton = new JButton("Leave Group"); 
         JButton viewButton = new JButton("View Group"); 
         String role=memberManager.getMemberById(userId, currentGroup).getRole();
         ArrayList<Member> members=results.get(i).getMembers();
           leaveButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if(role.equals("Primary Admin"))
                    {
          JOptionPane.showMessageDialog(SearchResultsFrame.this, "You must select another Primary Admin first!","Error",JOptionPane.ERROR_MESSAGE);
                    }
            else{

                 memberManager.leaveGroup(currentGroup, userId,members.indexOf(member));

               
              
                 

                 viewButton.setEnabled(false);
                 leaveButton.setEnabled(false);
                 leaveButton.setText("Left group");
                 groupResults.revalidate();
                 groupResults.repaint();
                //displayGroupResults(results,userId);
                 }
              }
            });
         
         viewButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if(currentGroup.getMembers().contains(member))
                    {
                        GroupFrame gf=new GroupFrame(currentGroup,userId,postCounter,memberManager);
                        viewButton.setEnabled(false);
                     dispose();
                    }
                    else
                    { 
                      JOptionPane.showMessageDialog(SearchResultsFrame.this,"You are not a member!","Error",JOptionPane.ERROR_MESSAGE);   
                    }
                 
                }
            });
       
            
          groupPanel.add(leaveButton);
          groupPanel.add(viewButton);
        }
        else
        {
            JButton joinButton = new JButton("Join Group");
            joinButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                 requestManager.sendJoinRequest(userId,searched);
                 joinButton.setEnabled(false);
                 joinButton.setText("Join Request Sent");
                }
            });
             groupPanel.add(joinButton);
        }
        
        
       groupResults.add(groupPanel);
          
        }
        groupResults.revalidate();
        groupResults.repaint();
    }
    
    
    
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        groupResults = new javax.swing.JPanel();
        groupScroll = new javax.swing.JScrollPane();
        userLabel = new javax.swing.JLabel();
        groupLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Search Results");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Username", "Birthdate", "Status", "", ""
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jButton1.setText("Add Friend");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Remove Friend");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Block");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("View Profile");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setText("Back");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout groupResultsLayout = new javax.swing.GroupLayout(groupResults);
        groupResults.setLayout(groupResultsLayout);
        groupResultsLayout.setHorizontalGroup(
            groupResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(groupResultsLayout.createSequentialGroup()
                .addComponent(groupScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 427, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 12, Short.MAX_VALUE))
        );
        groupResultsLayout.setVerticalGroup(
            groupResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(groupScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
        );

        userLabel.setText("User Results:");

        groupLabel.setText("Group Results:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(userLabel)
                            .addComponent(groupResults, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(groupLabel)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton1)
                    .addComponent(userLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(groupLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(groupResults, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 211, Short.MAX_VALUE)
                        .addComponent(jButton5)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        int selectedRow = jTable1.getSelectedRow();
    if (selectedRow != -1) {
        int userId = (int) jTable1.getValueAt(selectedRow, 4); // Hidden userId column
        String friendStatus = (String) jTable1.getValueAt(selectedRow, 3); // Friend Status column
        System.out.println((String) jTable1.getValueAt(selectedRow, 3));

        if (userId == id) {
            JOptionPane.showMessageDialog(this, "You cannot send a friend request to yourself.");
            return;
        }

        switch (friendStatus) {
            case "Friend":
                JOptionPane.showMessageDialog(this, "This person is already your friend.");
                break;
            case "Pending Sent":
                JOptionPane.showMessageDialog(this, "Friend request already sent.");
                break;
            case "Pending Received":
                AcceptRequest accept = new AcceptRequest(userManager, userId, id);
                accept.accept();
                JOptionPane.showMessageDialog(this, "Friend request accepted from " + jTable1.getValueAt(selectedRow, 0));
                jTable1.setValueAt("Friend", selectedRow, 3); // Update status in the table
                break;
            case "Not Friend":
                SendRequest request = new SendRequest(userManager, id, userId);
                request.addFriend();
                JOptionPane.showMessageDialog(this, "Friend request sent to " + jTable1.getValueAt(selectedRow, 0));
                jTable1.setValueAt("Pending Sent", selectedRow, 3); // Update status in the table
                break;
        }
    } else {
        JOptionPane.showMessageDialog(this, "Select a user to add as a friend.");
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        int selectedRow = jTable1.getSelectedRow();
    if (selectedRow != -1) {
        int userId = (int) jTable1.getValueAt(selectedRow, 4);
        String friendStatus = (String) jTable1.getValueAt(selectedRow, 3);

        if (userId == id) {
            JOptionPane.showMessageDialog(this, "You cannot remove yourself.");
            return;
        }

        if ("Friend".equals(friendStatus)) {
            RemoveFromFriends removeRequest = new RemoveFromFriends(userManager);
            removeRequest.remove(id, userId);
            JOptionPane.showMessageDialog(this, "Removed friend: " + jTable1.getValueAt(selectedRow, 0));
            jTable1.setValueAt("Not Friend", selectedRow, 3); // Update status in the table
        } else {
            JOptionPane.showMessageDialog(this, "This person is not your friend.");
        }
    } else {
        JOptionPane.showMessageDialog(this, "Select a user to remove from friends.");
    }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        int selectedRow = jTable1.getSelectedRow();
    if (selectedRow != -1) {
        int userId = (int) jTable1.getValueAt(selectedRow, 4);

        if (userId == id) {
            JOptionPane.showMessageDialog(this, "You cannot block yourself.");
            return;
        }

        BlockUser blockRequest = new BlockUser(userManager, id, userId);
        blockRequest.block();
        JOptionPane.showMessageDialog(this, "User blocked: " + jTable1.getValueAt(selectedRow, 0));
        ((DefaultTableModel) jTable1.getModel()).removeRow(selectedRow); // Remove from table
    } else {
        JOptionPane.showMessageDialog(this, "Select a user to block.");
    }  
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        int selectedRow = jTable1.getSelectedRow();
    if (selectedRow != -1) {
        int userId = (int) jTable1.getValueAt(selectedRow, 4);
        profileframe pf = new profileframe(post, users, userId);
        pf.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "Select a user to view their profile.");
    }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(SearchResultsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SearchResultsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SearchResultsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SearchResultsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                ArrayList<User> users = new GetUsersList().loadUsersList(); // Load users
            UserManager userManager = new UserManager(users); // Create UserManager
            int id = 0; // Replace with the current user's ID
            String name =new String();
            //new SearchResultsFrame(userManager, id,name).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel groupLabel;
    private javax.swing.JPanel groupResults;
    private javax.swing.JScrollPane groupScroll;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel userLabel;
    // End of variables declaration//GEN-END:variables
}
