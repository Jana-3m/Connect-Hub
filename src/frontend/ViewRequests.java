/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend;

import connect_hub.GetMemberRole;
import connect_hub.Group;
import connect_hub.GroupManager;
import connect_hub.GroupRequestsManager;
import connect_hub.Member;
import connect_hub.MemberManager;
import connect_hub.User;
import connect_hub.UserManager;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author HP
 */
public class ViewRequests extends javax.swing.JFrame {

    /**
     * Creates new form ViewRequests
     */
     private ArrayList<User> users;
     private JSONArray joinRequests;
     private MemberManager memberManager;
      private GroupManager groupManager;
      private UserManager userManager;
      private Group group;
    private GroupRequestsManager requestManager;
    private GetMemberRole memberRole;
    private int adminId;
    int postCounter;
     private  Group g;
     
    public ViewRequests(JSONArray joinRequests,Group group,int adminId,GroupManager groupManager,ArrayList<User> users,int postCounter) {
        this.joinRequests= joinRequests;
         this.users=users;
         userManager=new UserManager(users);
        this.groupManager=groupManager;
        groupManager.loadGroupsFromFile();
      memberManager=new MemberManager(groupManager,this);
        this.group=group;
      memberRole=new GetMemberRole();
     requestManager=new GroupRequestsManager(groupManager,memberRole,userManager,this);
     this.adminId=adminId;
      this.postCounter=postCounter;
      g=group;
      
        initComponents();
        
  
        
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS)); 
           JPanel requestsPanel=new JPanel();
           requestsPanel.setLayout(new FlowLayout(FlowLayout.LEFT)); 
            add(requestsPanel);
              //  requestsPanel.removeAll();
              //System.out.println(joinRequests);
        for (int i=0; i<joinRequests.length(); i++) {
            
     JSONObject request = joinRequests.getJSONObject(i);
     int index=i;
             int userId=request.getInt("userId");   //get the user's id (the user that sent the request)
             User u=userManager.getUserById(userId);
              //check if m is null (no member found for the given memberId)
        if (u == null) {
           //debugging msg
            continue;  //skip this iteration if no member is found
        }
          String name=u.getUsername();
          JLabel userLabel = new JLabel( name );
          
        JPanel userPanel = new JPanel();  //new JPanel for each user
        userPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
          userPanel.add(userLabel);
          requestsPanel.add(userLabel);
          
          JButton acceptButton = new JButton("Accept");   //accept request button
          JButton denyButton = new JButton("Deny");
        acceptButton.setEnabled(true);   
        denyButton.setEnabled(true);  
       
                    acceptButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
           requestManager.approveJoinRequest(adminId, userId,group.getName() );
            groupManager.loadGroupsFromFile();
         g=groupManager.getGroupByName(group.getName());   //group after updates
           acceptButton.setEnabled(false);
           denyButton.setEnabled(false);
            acceptButton.setText("Request Accepted");
            userLabel.setText("");
             userLabel.removeAll();
            requestsPanel.remove(userPanel);    //update the list
              requestsPanel.revalidate();
               requestsPanel.repaint();
                joinRequests.remove(index);
                        }
                    });
                    userPanel.add(acceptButton);
                    
       
                    denyButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                requestManager.denyJoinRequest(adminId,userId, group.getName());
            denyButton.setEnabled(false);
            acceptButton.setEnabled(false);
            denyButton.setText("Request Denied");
            userLabel.removeAll();
            requestsPanel.remove(userPanel);
           requestsPanel.revalidate();
         requestsPanel.repaint();
             joinRequests.remove(index);
                        }
                    });
          userPanel.add(denyButton);            
      requestsPanel.add(userPanel);
        }
       requestsPanel.revalidate();
       requestsPanel.repaint(); 
       setVisible(true);
        
        
        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Back = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Back.setText("Back");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(355, Short.MAX_VALUE)
                .addComponent(Back, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Back, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(260, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        // TODO add your handling code here:
        dispose();
      //new GroupFrame(g,adminId,postCounter,memberManager);
      
    }//GEN-LAST:event_BackActionPerformed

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
            java.util.logging.Logger.getLogger(ViewRequests.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ViewRequests.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ViewRequests.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ViewRequests.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
               // new ViewRequests().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back;
    // End of variables declaration//GEN-END:variables
}
