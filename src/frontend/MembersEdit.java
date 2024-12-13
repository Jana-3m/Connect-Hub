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
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import org.json.JSONArray;

/**
 *
 * @author HP
 */
public class MembersEdit extends javax.swing.JFrame {

    /**
     * Creates new form MembersEdit
     */
    private ArrayList<User> users;
     private MemberManager memberManager;
      private GroupManager groupManager;
      private UserManager userManager;
      private Group group;
    private GroupRequestsManager requestManager;
    private GetMemberRole memberRole;
   private int adminId;
    private ArrayList<Group> groups;
   
   
    public MembersEdit(Group currentGroup, int adminId, GroupManager groupManager,ArrayList<User> users,ArrayList<Group> groups,UserManager userManager) {
         setVisible(true);
        this.group=currentGroup;
       this.adminId=adminId;      //may be primary or admin
        this.groupManager=groupManager;
        groupManager.loadGroupsFromFile();
        this.users=users;
      memberManager=new MemberManager(groupManager,this);
      this.groups=groups;
      this.userManager= userManager;
      memberRole=new GetMemberRole();
      requestManager=new GroupRequestsManager(groupManager,memberRole,userManager,this);
      ArrayList<Member> members=currentGroup.getMembers();
      
        initComponents();
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));       
  


membersPanel.setLayout(new BoxLayout(membersPanel, BoxLayout.Y_AXIS));
membersPanel.removeAll();

        for(int i=0; i<members.size() ; i++)
        {
        Member member=memberManager.getMemberById(adminId, group);  //current user
       // Member m=memberManager.getMemberById(adminId, group);
          JPanel panel = new JPanel();
         panel.setLayout(new FlowLayout(FlowLayout.LEFT)); 
         String name=members.get(i).getUser().getUsername();
         JLabel userLabel = new JLabel( name );
         userLabel.setFont(new Font("Arial", Font.PLAIN, 11));
         panel.add(userLabel);
         
         
          int memberId=members.get(i).getUser().getUserId();   //id of the selected member in list
          Member m=memberManager.getMemberById(memberId, group);
          String memberRole=members.get(i).getRole();
          
          if(member.getRole().equals("Admin") && memberRole.equals("Admin"))
          continue;
          
          
          if(memberRole.equals("Primary Admin"))
          continue;                                   //skip showing the primary admin in the list
          
          if(requestManager.hasAdminPrivileges(adminId, group.getName())) //ADMIN OR PRIMARY
          {
           JButton promoteButton=null;
          JButton demoteButton=null; 
            JButton removeButton = new JButton("Remove");
            removeButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {

         ArrayList<Group>g= memberManager.removeMemberFromGroup(group, memberId,members.indexOf(m));
        
           groupManager.saveGroupsToFile(g);
           groupManager.loadGroupsFromFile();

           removeButton.setEnabled(false);
           
           
           if(promoteButton!= null && demoteButton!=null)
           {
               promoteButton.setEnabled(false);
               demoteButton.setEnabled(false);
           }
           removeButton.setText("Member Removed");
           userLabel.removeAll();
           membersPanel.remove(panel);
           membersPanel.revalidate();
           membersPanel.repaint();
                        }
                    });
             panel.add(removeButton);
            
          }
       
    
            
              if(member.getRole().equals("Primary Admin"))                 //PRIMARY ONLY
            {
          JButton promoteButton = new JButton("Promote");   //accept request button
          JButton demoteButton = new JButton("Demote");
          
                   promoteButton.addActionListener(new ActionListener() {  //Promote action
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if(memberRole.equals("Member"))   //if a normal memebr is promoted
                           {
             memberManager.promoteToAdmin(group,memberId ,members.indexOf(m)); 
             
             //groupManager.saveGroupsToFile(groups);         //SAVE
             promoteButton.setEnabled(false);
            groupManager.loadGroupsFromFile();
           demoteButton.setEnabled(false);
          promoteButton.setText("Member promoted to Admin");
          //dispose();
                            }
            else  if(memberRole.equals("Admin"))               //if the selected is an Admin
          {
              memberManager.promoteToPrimaryAdmin(group, memberId,members.indexOf(m));
              
          promoteButton.setEnabled(false);
          demoteButton.setEnabled(false);
          promoteButton.setText("Admin promoted to Primary Admin"); 
          userLabel.removeAll();        
           membersPanel.remove(panel);
           membersPanel.revalidate();
           membersPanel.repaint();
           }
                   }
                    });
                    panel.add(promoteButton);
                    
            demoteButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
             if(memberRole.equals("Admin"))
            { 
           memberManager.demoteToMember(group, memberId,members.indexOf(m));   
           groupManager.loadGroupsFromFile();
           promoteButton.setEnabled(false);
           demoteButton.setEnabled(false); 
            }
             else
          JOptionPane.showMessageDialog(MembersEdit.this, "Can't demote a Member","Error",JOptionPane.ERROR_MESSAGE);
                        demoteButton.setEnabled(false);}  
                    });
          panel.add(demoteButton);            
          //membersPanel.add(userPanel);  
            }
          membersPanel.add(panel); 
        }
        membersPanel.revalidate();
         membersPanel.repaint();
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
        titleLabel = new javax.swing.JLabel();
        membersPanel = new javax.swing.JPanel();
        memberScroll = new javax.swing.JScrollPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Member Roles");

        Back.setText("Back");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });

        titleLabel.setText("Member List:");

        javax.swing.GroupLayout membersPanelLayout = new javax.swing.GroupLayout(membersPanel);
        membersPanel.setLayout(membersPanelLayout);
        membersPanelLayout.setHorizontalGroup(
            membersPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, membersPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(memberScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 286, Short.MAX_VALUE)
                .addContainerGap())
        );
        membersPanelLayout.setVerticalGroup(
            membersPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(membersPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(memberScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 219, Short.MAX_VALUE)
                .addGap(21, 21, 21))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(membersPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(84, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Back))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(titleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Back))
                .addGap(18, 18, 18)
                .addComponent(membersPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        // TODO add your handling code here:
        dispose();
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
            java.util.logging.Logger.getLogger(MembersEdit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MembersEdit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MembersEdit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MembersEdit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
              //  new MembersEdit().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back;
    private javax.swing.JScrollPane memberScroll;
    private javax.swing.JPanel membersPanel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
