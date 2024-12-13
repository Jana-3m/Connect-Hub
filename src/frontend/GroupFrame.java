/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend;

import connect_hub.Content;
import connect_hub.GetMemberRole;
import connect_hub.Group;
import connect_hub.GroupManager;
import connect_hub.GroupRequestsManager;
import connect_hub.Member;
import connect_hub.MemberManager;
import connect_hub.Notification;
import connect_hub.NotificationFactory;
import connect_hub.NotificationManager;
import connect_hub.Post;
import connect_hub.PostManager;
import connect_hub.User;
import connect_hub.UserManager;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author HP
 */
public class GroupFrame extends javax.swing.JFrame {

    /**
     * Creates new form GroupFrame
     */
    private Group group;
    private ArrayList<Post> posts;
    private int userId;
    private File image;
    private String imagePath="";
    private static int postCounter;
    private GroupManager groupManager;
    private UserManager userManager;
    private ArrayList<User> users;
    private PostManager postManager;
    private MemberManager memberManager;
    private JSONArray joinRequests;
    private GroupRequestsManager requestManager;
    private GetMemberRole memberRole;
    private ArrayList<Group> groups;
    private int groupId;

    Group g;

    NotificationFactory nf;
    
    
    
    //
    static ArrayList<Notification> allNotf=new ArrayList<>();
    static ArrayList<Notification> notf = new ArrayList<>();
    static NotificationManager nm = new NotificationManager(notf);
    static int notfCounter= 1;

    
    public GroupFrame(Group group,int userId,int postCounter,MemberManager memberManager) {
       //
       
       this.allNotf=nm.readNotifications();
        notfCounter=allNotf.size();
       
        this.userId=userId;  //may be an admin/primary or normal member (current user)
        this.group=group; 
        this.groupId=group.getGroupId();
        this.postCounter=postCounter;
        this.users=new ArrayList<>();
        userManager=new UserManager(users);
        groupManager=new GroupManager(userManager);
        groupManager.loadGroupsFromFile();
       groups=groupManager.getGroupsList();
        
       // postManager=new PostManager("groupPosts.json");
        posts=group.getPosts();
        
        this.memberManager=memberManager; 
        memberRole=new GetMemberRole();
        requestManager=new GroupRequestsManager(groupManager,memberRole,userManager,this);
       
        
        initComponents();
        setVisible(true);
        DisplayGroupPosts(posts);
     
       ArrayList<Post> posts=group.getPosts();   
      ImageIcon icon=new ImageIcon(group.getGroupPicture());
      Image img = icon.getImage();  
      Image scaledImg = img.getScaledInstance(100, 100, Image.SCALE_SMOOTH);  //scaling the photo
      icon = new ImageIcon(scaledImg); 
      groupPhoto.setIcon(icon);   //display group photo
   
       DefaultListModel <String> list=new DefaultListModel<>();
       list.addElement(group.getDescription());
       description.setModel(list);
       String role=memberManager.getMemberById(userId, group).getRole();
       if(role.equals("Primary Admin") || role.equals("Admin"))
        AdminDisplay();   //displays admin/primaryAdmin buttons
      
    }
    
    
    public void AdminDisplay()    //approve\decline request buttons for both admins
    {
        joinRequests=requestManager.getJoinRequests(group.getName());
      //setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS)); 
   JButton acceptJoin = new JButton("Join Requests");
  acceptJoin.setBounds(495, 50, 120, 27);  // x, y, width, height
       add(acceptJoin);   
        acceptJoin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            ViewRequests view=new ViewRequests(joinRequests,group,userId,groupManager,userManager.loadUsersList(), postCounter);
          
            group=groupManager.getGroupByName(group.getName());  //updating group variable
          // dispose();
            } }); 
  JButton promote= new JButton("Manage Members");     
        promote.setBounds(495, 85, 139, 27);
        add(promote);
        groupManager.loadGroupsFromFile();
        //Group g=groupManager.getGroupByName(group.getName());
        
        promote.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //groupManager.loadGroupsFromFile();
                groups=groupManager.getGroupsList();
                g=groupManager.getGroupByName(group.getName());
                group=g;
            MembersEdit m=new MembersEdit(g,userId,groupManager,userManager.loadUsersList(),groupManager.getGroupsList(),userManager);

            } });  
        
      if(memberManager.getMemberById(userId, group).getRole().equals("Primary Admin"))  
      {
         JButton delete= new JButton("Delete Group");     
        delete.setBounds(10, 360, 139, 27);
        add(delete); 
         delete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            deleteGroup(group.getGroupId());
            dispose();       
            } }); 
       
      }
    
    }
   
    
    public void DisplayGroupPosts(ArrayList<Post> posts)     
    {
      postsScroll.setLayout(new BoxLayout(postsScroll, BoxLayout.Y_AXIS));
      
      for(Post post:posts)
      {
      String content = post.getContent().getContent();
      String timestamp = post.getContent().getTimeStamp().toString();  //get timestamp
      String displayText = content + " - " + timestamp;        //combine both content and timestamp into one string
        ///new 
       String image=post.getContent().getImage();
       JPanel postPanel= new JPanel();
        postPanel.setLayout(new BoxLayout(postPanel, BoxLayout.Y_AXIS));
       JTextArea postText = new JTextArea(displayText);
        postText.setWrapStyleWord(true);
        postText.setLineWrap(true);
        postText.setEditable(false);
        postText.setBackground(new Color(240, 240, 240));
       // System.out.println("Image Path: " + image);
         if ( image!= null )
         {
            ImageIcon ic = new ImageIcon( post.getContent().getImage());
            Image img=ic.getImage();
           Image resizedImg = img.getScaledInstance(150, 150, 150);
            ic = new ImageIcon(resizedImg);
            JLabel imageLabel = new JLabel(ic);
            //imageLabel.setIcon(i);
            postPanel.add(imageLabel); //adding image to the post
           
        }
        postPanel.add(postText);     //add text to post
        postsScroll.add(postPanel);   //add the post panel to the posts container
        postsScroll.revalidate();     //refreshing the panel
        postsScroll.repaint();
        
      
     }
   scrollPane.revalidate();
    scrollPane.repaint();   
      }
    
    public void deleteGroup(int groupId) {
        // Find and remove the group
        Group groupToRemove = null;
        for (Group group : groups) {
            if (group.getGroupId() == groupId) {
                groupToRemove = group;
                break;
            }
        }

        if (groupToRemove != null) {
            groups.remove(groupToRemove); // Remove the group
            groupManager.saveGroupsToFile(groups); // Save updated groups to file
            JOptionPane.showMessageDialog(this,"Group is deleted successfully");
           // System.out.println("Group with ID " + groupId + " deleted successfully.");
        } else {
            System.out.println("Group with ID " + groupId + " not found.");
        }
    } 
    
  
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        groupPhoto = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        description = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Post = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        postsScroll = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        PostTextArea = new javax.swing.JTextArea();
        AddImage = new javax.swing.JButton();
        Back = new javax.swing.JButton();
        Leave = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("View Group");

        jScrollPane1.setViewportView(description);

        jLabel1.setText("Descrption:");

        jLabel2.setText("Group Photo:");

        Post.setText("Post");
        Post.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PostActionPerformed(evt);
            }
        });

        scrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        javax.swing.GroupLayout postsScrollLayout = new javax.swing.GroupLayout(postsScroll);
        postsScroll.setLayout(postsScrollLayout);
        postsScrollLayout.setHorizontalGroup(
            postsScrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 547, Short.MAX_VALUE)
        );
        postsScrollLayout.setVerticalGroup(
            postsScrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 229, Short.MAX_VALUE)
        );

        scrollPane.setViewportView(postsScroll);

        PostTextArea.setColumns(20);
        PostTextArea.setRows(5);
        PostTextArea.setText("Say Something . . .");
        jScrollPane2.setViewportView(PostTextArea);

        AddImage.setText("Add Image");
        AddImage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddImageActionPerformed(evt);
            }
        });

        Back.setText("Back");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });

        Leave.setText("Leave");
        Leave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LeaveActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(groupPhoto, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(90, 90, 90))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(Post, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(AddImage))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Back)
                        .addGap(20, 20, 20))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Leave)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Back))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Post)
                            .addComponent(AddImage)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(groupPhoto, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Leave)
                        .addContainerGap())))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void PostActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PostActionPerformed
        // TODO add your handling code here:
      String contentText = PostTextArea.getText();
      String contentId = Integer.toString(postCounter);  
      postCounter++;
     String authorId = String.valueOf(userId);
     Content c = new Content(contentId,authorId,contentText,LocalDate.now(),imagePath);
        Post p=new Post(c);
        posts.add(p);
        groups.get(groupId-1).setPosts(posts);
      //group.setPosts(posts);
      groupManager.saveGroupsToFile(groups);
      // postManager.saveToFile(posts);  //save to group posts file
      int postId=Integer.parseInt(contentId);
      int user1=Integer.parseInt(authorId);
      int groupID=group.getGroupId();
      String groupName = group.getName();
      ArrayList<Integer> memberIds=groupManager.getAllMemberIdsByGroupId(groupID);
      for (int user2:memberIds){
          if(user2!= user1){
      NotificationFactory.createNotification("GroupPost",notfCounter, user1, user2, groupID, postId);
          notfCounter++;
          }
      }
       ArrayList<Post> newPost=new ArrayList<>();
       newPost.add(p);
       DisplayGroupPosts(newPost);
       newPost.clear();
       // System.out.println("group posts saved to file");
        //saveto group posts file
      
    }//GEN-LAST:event_PostActionPerformed

    private void AddImageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddImageActionPerformed
        // TODO add your handling code here:
         JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            image = fileChooser.getSelectedFile();
            imagePath = image.getAbsolutePath();
        }
    }//GEN-LAST:event_AddImageActionPerformed

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_BackActionPerformed

    private void LeaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LeaveActionPerformed
        // TODO add your handling code here:
        Member m=memberManager.getMemberById(userId, group);
        if(memberManager.getMemberById(userId, group).getRole().equals("Primary Admin")) //checking if member is a primary admin
        { 
          JOptionPane.showMessageDialog(this, "You must select another Primary Admin first!","Error",JOptionPane.ERROR_MESSAGE);
        }
        else
        {
            memberManager.leaveGroup(group, userId,group.getMembers().indexOf(m));
            dispose();  //after leaving you shouldn't be able to view group again
        }
        
    }//GEN-LAST:event_LeaveActionPerformed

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
            java.util.logging.Logger.getLogger(GroupFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GroupFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GroupFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GroupFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //new GroupFrame(group).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddImage;
    private javax.swing.JButton Back;
    private javax.swing.JButton Leave;
    private javax.swing.JButton Post;
    private javax.swing.JTextArea PostTextArea;
    private javax.swing.JList<String> description;
    private javax.swing.JLabel groupPhoto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel postsScroll;
    private javax.swing.JScrollPane scrollPane;
    // End of variables declaration//GEN-END:variables
}
