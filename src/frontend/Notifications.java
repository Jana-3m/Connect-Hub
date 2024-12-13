/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend;

import connect_hub.AcceptFriendRequest;
import connect_hub.AcceptRequest;
import connect_hub.DeclineRequest;
import connect_hub.GetRequests;
import connect_hub.GetUsersList;
import connect_hub.Group;

import connect_hub.GroupActivityNotification;
import connect_hub.GroupManager;
import connect_hub.Member;
import connect_hub.MemberManager;

import connect_hub.GroupManager;
import connect_hub.GroupPostNotification;
import connect_hub.GroupRoleNotification;
import connect_hub.Notification;
import connect_hub.NotificationFactory;
import connect_hub.NotificationManager;
import connect_hub.User;
import connect_hub.UserManager;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import static javax.swing.UIManager.getInt;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author USER
 */
public class Notifications extends javax.swing.JFrame {

    static ArrayList<Notification> allNotf = new ArrayList<>();
    ArrayList<Notification> displayed = new ArrayList<>();
    static int userId;
    static ArrayList<User> users = new ArrayList<>();
    static UserManager u = new UserManager(users);
    static ArrayList<Notification> notf = new ArrayList<>();

    static NotificationManager nm = new NotificationManager(notf);
    static int notfCounter= 1;
    GroupManager gm=new GroupManager(u);
    ArrayList<Group> group=new ArrayList<>();
    /**
     * Creates new form Notifications
     */
    public Notifications(int userId,ArrayList<User> users,UserManager u,ArrayList<Group> group,GroupManager gm) {
        initComponents();
        this.userId=userId;
        this.users=users;
        this.u=u;
        this.group=group;
        this.gm=gm;
        users=u.loadUsersList();
        group=gm.getGroupsList();
        this.allNotf=nm.readNotifications();
        System.out.println(""+allNotf.size());
        System.out.println(""+notf);
        notfCounter=allNotf.size();
        loadNotifications(userId);
    }

    public void loadNotifications(int userID) {
        DefaultListModel<String> jlist1 = new DefaultListModel<>();
        for (Notification n : allNotf) {
            int id = n.getUser1();

            if (n.getUser2() == userId & !n.getSeen()) {
                
                if (n.getType().equals("FriendRequest")) {
                    displayed.add(n);
                    String username = users.get(id - 1).getUsername();
                    jlist1.addElement(username + " has sent you a friend request!");
                } else if (n.getType().equals("GroupActivity")) 
                {
                    int searchKey = userId;
                    int groupId= ((GroupActivityNotification) n).getGroupID();
                        System.out.println("FEL FOR");
                        ArrayList<Member> m=grp.get(groupId-1).getMembers();
                        int flag=-1;
                        for (Member member: m)
                        {
                            
                            if(member.getUser().getUserId()==searchKey)
                            {
                                jlist1.addElement("You have been added to group: "+ grp.get(groupId-1).getName());
                                displayed.add(n); 
                                flag=1;
                                break;
                            }
                        }
                        if (flag==-1)
                            jlist1.addElement("You have been removed from group: "+ grp.get(groupId-1).getName());
                }
              else if
                    (n.getType().equals("GroupPost")&(!n.getSeen()) & n.getUser2() == userId)
            {System.out.println("Loading notification of type: " + n.getType());
                
                displayed.add(n);
               
                String username=users.get(id-1).getUsername();
                int groupid = ((GroupPostNotification) n).getGroupID();
                String groupname=group.get(groupid).getName();
                System.out.println(groupid);
                System.out.println(groupname);
                jlist1.addElement(username+" added post in group"+groupname);
                nm.saveNotification();
        }else if((n.getType().equals("GroupRole")&(!n.getSeen()) & n.getUser2() == userId)){
            System.out.println("Loading notification of type: " + n.getType());
        displayed.add(n);
        String username=users.get(id-1).getUsername();
                int groupid = ((GroupRoleNotification) n).getGroupID();
                String groupname=(group.get(groupid-1).getName());
                System.out.println(groupid);
                System.out.println(groupname);
                jlist1.addElement(username+" promoted to admin in group ");
                nm.saveNotification();
    
        }
            }
        }
        nm.saveNotification();
        jList1.setModel(jlist1);
    }


            if (n.getType().equals("FriendRequest")&(!n.getSeen()) & n.getUser2() == userId)
            {System.out.println("Loading notification of type: " + n.getType());
                displayed.add(n);
                String username=users.get(id-1).getUsername();
              
                jlist1.addElement(username+" has sent you a friend request!");
                nm.saveNotification();
            }
            
            //else if  (n.getType().equals("GroupAddition")&(!n.getSeen()) & n.getUser2() == userId){
       // displayed.add(n);
       // System.out.println("Loading notification of type: " + n.getType());
       // String username=users.get(id-1).getUsername();
       // int groupid2 = ((GroupPostNotification) n).getGroupID();
        //  String groupname2=group.get(id-1).getName();
                //System.out.println(groupid);
          //      //System.out.println(groupname);
           //     jlist1.addElement(username+" request to join group  accepted  in group");
      //  nm.saveNotification();
      //  }
        
    }
    jList1.setModel(jlist1);
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane3 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jScrollPane3.setViewportView(jList1);

        jButton1.setText("View");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(161, 161, 161))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addGap(39, 39, 39))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int selectedIndex = jList1.getSelectedIndex();  //ADDITIONS NEEDED!!!--done
        Notification required = displayed.get(selectedIndex);
        if (required.getType().equals("FriendRequest")) {
            Object[] options = {"Accept", "Decline"};
            int response = JOptionPane.showOptionDialog(this, "New Friend Request from user: ", "Friend Request", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
            if (response == 0) {
                // Accept
                AcceptRequest acceptRequest = new AcceptRequest(u, required.getUser1(), required.getUser2());
                acceptRequest.accept();
                JOptionPane.showMessageDialog(this, "You are now friends!");

            } else if (response == 1) {
                // Delete
                DeclineRequest declineRequest = new DeclineRequest(u, required.getUser1(), required.getUser2());
                declineRequest.declineRequest();
                JOptionPane.showMessageDialog(this, "Friend Request Declined.");
            } else {
                // X pressed
                JOptionPane.showMessageDialog(this, "No action taken.");
            }
        } else if (required.getType().equals("GroupActivity")) {
                
        }
        required.setSeen(true);
        displayed.remove(selectedIndex);
        DefaultListModel<String> listModel = (DefaultListModel<String>) jList1.getModel();

        listModel.remove(selectedIndex);
        jList1.setModel(listModel);
        nm.saveNotification();


    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(Notifications.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Notifications.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Notifications.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Notifications.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                ArrayList<User> users = new GetUsersList().loadUsersList(); // Load users
                UserManager userManager = new UserManager(users); // Create UserManager
               ArrayList<Group> group=new ArrayList<>();
                GroupManager gm=new GroupManager(u);
    
                new Notifications(userId, users, u,group,gm).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JList<String> jList1;
    private javax.swing.JScrollPane jScrollPane3;
    // End of variables declaration//GEN-END:variables
}
