/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend;

import connect_hub.PostManager;
import connect_hub.Post;
import connect_hub.Profile;
import connect_hub.User;
import connect_hub.UserManager;
import connect_hub.profileManager;
import static frontend.NewsFeedFrame.userId;
import static frontend.NewsFeedFrame.users;
import java.awt.Color;
import java.awt.Image;
import java.io.File;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;

/**
 *
 * @author HP
 */
public class profileframe extends javax.swing.JFrame {

    Profile profile;
    PostManager postManager;
    static Post post;
    ArrayList<Post> posts;
    private File profileImageFile, coverImageFile;
    ArrayList<User> users;
    int userID;
    profileManager pm;
    ArrayList<Profile> profiles; 
    UserManager uManager;
    public profileframe(Post post,ArrayList<User> users, int userID) {
        initComponents();
        this.setVisible(true);
        this.post=post;
        profile = new Profile(); // Initialize the Profile object
        postManager = new PostManager("posts.json");
        posts =PostManager.readPosts();
        this.userID=userID;
        this.users=users;
        uManager=new UserManager(users);
       profiles= profileManager.readProfile();
        pm=new profileManager(profiles);
        loadAllposts();         //load the profile of the current user
        displayProfilePhoto();
        
    }
    
public void loadAllposts(){
 
  DefaultListModel <String> list=new DefaultListModel<>();
  
ArrayList<Post> userPosts = postManager.getPostOfUser(userID);
 postsScroll.setLayout(new BoxLayout(postsScroll, BoxLayout.Y_AXIS));
  for(Post post:userPosts)
  {
      String content = post.getContent().getContent();
      String timestamp = post.getContent().getTimeStamp().toString();   //get timestamp
      String displayText = content + " - " + timestamp;    //combine both content and timestamp into one string
      //new
      String image=post.getContent().getImage();
       JPanel postPanel= new JPanel();
        postPanel.setLayout(new BoxLayout(postPanel, BoxLayout.Y_AXIS));
       JTextArea postText = new JTextArea(displayText);
        postText.setWrapStyleWord(true);
        postText.setLineWrap(true);
        postText.setEditable(false);
        postText.setBackground(new Color(240, 240, 240));
        System.out.println("Image Path: " + image);
         if ( image!= null )
         {
           ImageIcon i = new ImageIcon( post.getContent().getImage());
           Image img=i.getImage();
           Image resizedImg = img.getScaledInstance(200, 200, 200);
            i = new ImageIcon(resizedImg);
            JLabel imageLabel = new JLabel(i);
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



public void displayProfilePhoto() {
    
    //get the current user's profile photo from the profile list
    Profile currentProfile = profiles.get(userID - 1);         //Assuming userID corresponds to the profile index
    String profilePhotoPath = currentProfile.getProfilePhoto();

    //load the image for the button
    ImageIcon profileImage = new ImageIcon(profilePhotoPath);
    Image img=profileImage.getImage();
    Image resizedImg = img.getScaledInstance(200, 150, 150);
     profileImage= new ImageIcon(resizedImg);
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
       // for (Post posts : posts) {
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
        ProfileTitle = new javax.swing.JLabel();
        BioTitle = new javax.swing.JLabel();
        editProfileText = new javax.swing.JLabel();
        editCoverText = new javax.swing.JLabel();
        Back = new javax.swing.JButton();
        Logout = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        postsScroll = new javax.swing.JPanel();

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

        ProfileTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        ProfileTitle.setText("profile photo");

        BioTitle.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BioTitle.setText("Bio");

        editProfileText.setText("Click To Edit");

        editCoverText.setText("Click To Edit");

        Back.setText("Back");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });

        Logout.setText("Logout");
        Logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutActionPerformed(evt);
            }
        });

        scrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        javax.swing.GroupLayout postsScrollLayout = new javax.swing.GroupLayout(postsScroll);
        postsScroll.setLayout(postsScrollLayout);
        postsScrollLayout.setHorizontalGroup(
            postsScrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 478, Short.MAX_VALUE)
        );
        postsScrollLayout.setVerticalGroup(
            postsScrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 289, Short.MAX_VALUE)
        );

        scrollPane.setViewportView(postsScroll);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ProfileTitle)
                            .addComponent(profileButton, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(editProfileText, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(Back))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(editCoverText, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(coverButton, javax.swing.GroupLayout.PREFERRED_SIZE, 459, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(changePassword)
                            .addComponent(BioTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(bioText, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(changeBio, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Logout, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(scrollPane, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 469, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Back))
                    .addComponent(ProfileTitle))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(profileButton, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(coverButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(editProfileText)
                    .addComponent(editCoverText, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(BioTitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bioText, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(changeBio)
                        .addGap(14, 14, 14)
                        .addComponent(changePassword)
                        .addGap(0, 150, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(Logout)))
                .addContainerGap())
        );

        scrollPane.getAccessibleContext().setAccessibleName("");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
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

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        // TODO add your handling code here:
        //NewsFeedFrame n=new NewsFeedFrame();
        //n.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BackActionPerformed

    private void LogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutActionPerformed
        // TODO add your handling code here:
         int logout=JOptionPane.showConfirmDialog(this,"Are you sure you want to logout?","Log Out",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
        if(logout==JOptionPane.YES_OPTION)
        {
        users.get(userId-1).setStatus("offline");
        uManager.saveUsersToFile(users);
        System.exit(0);
        }
    }//GEN-LAST:event_LogoutActionPerformed

    private void updateProfileUI(String photoPath) {
        ImageIcon icon = new ImageIcon(photoPath);
        Image img=icon.getImage();
        Image resizedImg = img.getScaledInstance(200, 150, 150);
        icon= new ImageIcon(resizedImg);
        profileButton.setIcon(icon);  //update the button's icon
    }

    private void updateCoverUI(String photoPath) { //to update the cover photo button
        ImageIcon icon = new ImageIcon(photoPath);
        Image img=icon.getImage();
        Image resizedImg = img.getScaledInstance(500, 150, 150);
        icon= new ImageIcon(resizedImg);
        coverButton.setIcon(icon);  //update the buttonicon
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
    private javax.swing.JButton Back;
    private javax.swing.JLabel BioTitle;
    private javax.swing.JButton Logout;
    private javax.swing.JLabel ProfileTitle;
    private javax.swing.JTextField bioText;
    private javax.swing.JButton changeBio;
    private javax.swing.JButton changePassword;
    private javax.swing.JButton coverButton;
    private javax.swing.JLabel editCoverText;
    private javax.swing.JLabel editProfileText;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel postsScroll;
    private javax.swing.JButton profileButton;
    private javax.swing.JScrollPane scrollPane;
    // End of variables declaration//GEN-END:variables
}
