/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import connect_hub.ChangePassword;
import connect_hub.PostManager;
import connect_hub.Posts;
import connect_hub.Profile;
import connect_hub.User;
import connect_hub.profileManager;
import java.awt.Component;
import java.awt.Image;
import java.awt.TextArea;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

/**
 *
 * @author HP
 */
public class profileframe extends javax.swing.JFrame {

    Profile profile;
   // photoUpdateImp p;
    //BioUpdateImp bio;
    PostManager postManager;
    static Posts post;
    ArrayList<Posts> posts;
    private File profileImageFile, coverImageFile;
     ArrayList<User> users;
    int userID;
    profileManager pm;
    ArrayList<Profile> profiles; 
    public profileframe(Posts post,ArrayList<User> users, int userID) {
        initComponents();
        this.setVisible(true);
        this.post=post;
        profile = new Profile(); // Initialize the Profile object
       // p = new photoUpdateImp();
       // bio = new BioUpdateImp();
        postManager = new PostManager(new ArrayList<Posts>());
        posts = new ArrayList<>();
        this.userID=userID;
        this.users=users;
        
        profiles= profileManager.readProfile();
        pm=new profileManager(profiles);
        
        //load the profile of the current user
        loadAllposts();
        displayProfilePhoto();
        
    }
    
public void loadAllposts(){
   int u=userID;
 
  DefaultListModel <String> list=new DefaultListModel<>();
   posts=PostManager.readPosts();
   
ArrayList<Posts> userPosts = postManager.getPostOfUser(u);
  for(Posts post:userPosts){
      String content = post.getContent().getContent();
        String timestamp = post.getContent().getTimeStamp().toString();  // Get timestamp
        // Combine both content and timestamp into one string
        String displayText = content + " - " + timestamp;
        list.addElement(displayText);
        
      
      ImageIcon i =new ImageIcon(post.getContent().getImage());
      jLabel5.setIcon(i);
      jList1.setModel(list);
      
  }
    
    
}
public void displayProfilePhoto() {
    // Get the current user's profile photo from the profile list
    Profile currentProfile = profiles.get(userID - 1); // Assuming userID corresponds to the profile index
    String profilePhotoPath = currentProfile.getProfilePhoto();

    // Load the image for the button
    ImageIcon profileImage = new ImageIcon(profilePhotoPath);
    
    // Assuming jButtonProfilePhoto is your button that displays the profile photo
    profileButton.setIcon(profileImage);  // Set the new image as button icon
    profileButton.repaint();  // Ensure the UI is updated immediately
}

public void handleProfilePhotoUpdate(String newProfilePhotoPath) {
    // Update the profile photo in the profileManager
    pm.updateProfileP(profiles.get(userID - 1), newProfilePhotoPath, userID);

    // Update the button to show the new profile photo
    displayProfilePhoto();
}
    /*
         public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("type", "post"); 
        json.put("content", post.getContent().toJson());
        json.put("likes", post.getLikes());
        json.put("Comments",post.getComments());
        return json;
    }
    public void saveToFile() {
    String fileName = "posts.json";

    try {
        FileWriter writer = new FileWriter(fileName);
        writer.write(toJson().toString(6));
        writer.close();
    } catch (IOException e) {
        System.out.println("Error saving post to file: " + e.getMessage());
    }
    }
}
     */
   // public void loadPosts(String filePath) {
      //  filePath = "posts.json";
       // try (Reader reader = new FileReader(filePath)) {
            //reader.read()

           // Gson gson = new Gson();
           // java.lang.reflect.Type postListType = new TypeToken<ArrayList<Posts>>() {
         //   }.getType();

       /// } catch (FileNotFoundException ex) {
        //    Logger.getLogger(profileframe.class.getName()).log(Level.SEVERE, null, ex);
       // } catch (IOException ex) {
       //     Logger.getLogger(profileframe.class.getName()).log(Level.SEVERE, null, ex);
       // }
       // for (Posts posts : posts) {
          //  postArea.setText(post.toString());
         //   postArea.setEditable(false);
            //add(postArea);

       // }

   // }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        profileButton = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        coverButton = new javax.swing.JButton();
        changeBio = new javax.swing.JButton();
        changePassword = new javax.swing.JButton();
        bioText = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("My Profile");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createCompoundBorder());

        profileButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/connect_hub/111.PNG"))); // NOI18N
        profileButton.setText("jButton1");
        profileButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                profileButtonActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Cover Photo");

        coverButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/connect_hub/blankcover.jpeg"))); // NOI18N
        coverButton.setText("jButton2");
        coverButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                coverButtonActionPerformed(evt);
            }
        });

        changeBio.setText("change bio");
        changeBio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changeBioActionPerformed(evt);
            }
        });

        changePassword.setText("change password");
        changePassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changePasswordActionPerformed(evt);
            }
        });

        bioText.setText("write bio");
        bioText.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bioTextActionPerformed(evt);
            }
        });

        jScrollPane2.setViewportView(jList1);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("profile photo");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Bio");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/connect_hub/111.PNG"))); // NOI18N
        jLabel5.setOpaque(true);

        jLabel4.setText("click to edit");

        jLabel6.setText("click to edit");

        jButton1.setText("Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(profileButton, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(coverButton, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(3, 3, 3)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(bioText, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(changeBio, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(91, 91, 91))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(changePassword)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(profileButton, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4)
                        .addGap(25, 25, 25)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(5, 5, 5)
                        .addComponent(coverButton, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addComponent(jLabel3)
                .addGap(1, 1, 1)
                .addComponent(bioText, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(changeBio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(changePassword)
                    .addComponent(jButton1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void changePasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changePasswordActionPerformed
        // TODO add your handling code here:
        ChangePassword change=new ChangePassword(userID,users);
        
    }//GEN-LAST:event_changePasswordActionPerformed

    private void bioTextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bioTextActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bioTextActionPerformed

    private void profileButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_profileButtonActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            profileImageFile = fileChooser.getSelectedFile();
            String profilePhotoPath = profileImageFile.getAbsolutePath();
            pm.updateProfileP(profile, profilePhotoPath,userID);
            updateProfileUI(profilePhotoPath);
        }

    }//GEN-LAST:event_profileButtonActionPerformed

    private void coverButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_coverButtonActionPerformed
        // Open file chooser for cover photo
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            coverImageFile = fileChooser.getSelectedFile();
            String coverPhotoPath = coverImageFile.getAbsolutePath();

            // Update cover photo and refresh UI
            pm.updateCoverP(profile, coverPhotoPath,userID);
            updateCoverUI(coverPhotoPath);
        }
    }//GEN-LAST:event_coverButtonActionPerformed

    private void changeBioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changeBioActionPerformed
        String newBio = bioText.getText();  // Get new bio from the Text Field

        if (!newBio.isEmpty()) {

            pm.updateBio(profile, newBio,userID);  // Update the bio
            JOptionPane.showMessageDialog(this, "Bio updated successfully!");
            bioText.setText(newBio);
        } else {
            JOptionPane.showMessageDialog(this, "Please enter a bio.");
        }

    }//GEN-LAST:event_changeBioActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        //NewsFeedFrame n=new NewsFeedFrame();
        //n.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void updateProfileUI(String photoPath) {
        ImageIcon icon = new ImageIcon(photoPath);
        profileButton.setIcon(icon);  // Update the button's icon
    }

    private void updateCoverUI(String photoPath) { //to update the cover photo button
        ImageIcon icon = new ImageIcon(photoPath);
        coverButton.setIcon(icon);  // Update the buttonicon
    }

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
            java.util.logging.Logger.getLogger(profileframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(profileframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(profileframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(profileframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
            //  new profileframe(post,users,userID).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField bioText;
    private javax.swing.JButton changeBio;
    private javax.swing.JButton changePassword;
    private javax.swing.JButton coverButton;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JList<String> jList1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton profileButton;
    // End of variables declaration//GEN-END:variables
}
