/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend;

import connect_hub.Content;
import connect_hub.GetFriendSuggestions;
import connect_hub.GetFriends;
import connect_hub.GetFriendsList;
import connect_hub.GetGroupSuggestions;
import connect_hub.GetMemberRole;
import connect_hub.Group;
import connect_hub.GroupManager;
import connect_hub.GroupRequestsManager;
import connect_hub.Member;
import connect_hub.MemberManager;
import connect_hub.PostManager;
import connect_hub.Post;
import connect_hub.SendRequest;
import connect_hub.Stories;
import connect_hub.User;
import connect_hub.UserManager;
import connect_hub.storiesManager;
import java.awt.Color;
import java.awt.Image;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author USER
 */
public class NewsFeedFrame extends javax.swing.JFrame {
//User u = new User();
static PostManager postManager;
static int postCounter= 1;
static ArrayList<Post> allposts;
static Post post;
static int userId;
static ArrayList<User> users;
private File image;
private String imagePath="";
static storiesManager sManager;
static Stories stories;
private UserManager uManager;
private JSONArray friendsArray;
private GetFriendsList g;
private UserManager userManager;
private GroupManager gpManager;
private MemberManager mManager;
private  ArrayList<Group> groups;


    /**
     * Creates new form UserPost
     */
    public NewsFeedFrame(int userId, ArrayList<User> users) {
        
        initComponents();
        this.userId=userId;
        this.users=users;
        this.post=post;
        this.postManager=new PostManager("posts.json");
        g=new GetFriendsList();
        friendsArray=g.getFriends(userId);
        this.allposts = postManager.readPosts();
        //this.allposts = postManager.readPosts();
        this.sManager=new storiesManager(new ArrayList<Stories>());
        this.userManager = new UserManager(users);
        //loadAllposts();
        postCounter= allposts.size();
        //loadAllStories();
       loadFriendsPosts();
        uManager=new UserManager(users);
        gpManager=new GroupManager(uManager);
          mManager = new MemberManager(gpManager, this);
       groups=gpManager.getGroupsList();
        
    populateFriendSuggestions(userId); // Populate the friend suggestions table
    populateGroupSuggestions(userId);
loadGroupPosts(); // Load group posts
}
/**
 * Loads and displays posts from groups the user is a member of.
 */
    
public void loadGroupPosts() {
    groupPostsScroll.removeAll(); // Clear previous posts
    groupPostsScroll.setLayout(new BoxLayout(groupPostsScroll, BoxLayout.Y_AXIS)); // Set layout

    boolean hasPosts = false;

    for (Group group : groups) {
        for (Member member : group.getMembers()) {
            if (member.getUser().getUserId() == userId) {
                // User is a member of this group
                ArrayList<Post> posts = group.getPosts();
                for (Post post : posts) {
                    displayGroupPost(post, group);
                    hasPosts = true;
                }
                break;
            }
        }
    }

    if (!hasPosts) {
        // Show a placeholder message if no posts are found
        JLabel noPostsLabel = new JLabel("No posts available from your groups.");
        noPostsLabel.setHorizontalAlignment(JLabel.CENTER);
        groupPostsScroll.add(noPostsLabel);
    }

    groupPostsScroll.revalidate();
    groupPostsScroll.repaint();
    jScrollPane5.revalidate();
    jScrollPane5.repaint();
}
private void displayGroupPost(Post post, Group group) {
    try {
        String content = post.getContent().getContent();
        String timestamp = post.getContent().getTimeStamp().toString();
        String groupName = group.getName();
        String author = post.getContent().getAuthorId();
    int authorId =Integer.parseInt(author);
    String authorName = userManager.getUserById(authorId).getUsername(); 

        String displayText = "[" + groupName + "] " + content + " - " + timestamp + " (Posted by: " + authorName + ")";
        String image = post.getContent().getImage();

        JPanel postPanel = new JPanel();
        postPanel.setLayout(new BoxLayout(postPanel, BoxLayout.Y_AXIS));
        postPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        JTextArea postText = new JTextArea(displayText);
        postText.setWrapStyleWord(true);
        postText.setLineWrap(true);
        postText.setEditable(false);
        postText.setBackground(new Color(240, 240, 240));
        postPanel.add(postText);

        if (image != null && !image.isEmpty()) {
            ImageIcon icon = new ImageIcon(image);
            Image img = icon.getImage();
            Image resizedImg = img.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            JLabel imageLabel = new JLabel(new ImageIcon(resizedImg));
            postPanel.add(imageLabel);
        }

        groupPostsScroll.add(postPanel);
    } catch (Exception e) {
        System.out.println("Error displaying post: " + e.getMessage());
    }
}

// Method to populate the friend suggestions table
private void populateFriendSuggestions(int userId) {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

    // Fetch friend suggestions as a JSON array containing only usernames
    GetFriendSuggestions friend = new GetFriendSuggestions(userId);
    JSONArray suggestions = friend.suggestFriends(); // Get friend suggestions as JSON array

    // Populate the table with usernames from the JSON array
    Object[] rowData = new Object[1]; // Only 1 column for username
    for (int i = 0; i < suggestions.length(); i++) {
        JSONObject suggestedUser = suggestions.getJSONObject(i);
        rowData[0] = suggestedUser.getString("username"); // Add only the username to the table
        model.addRow(rowData);
    }}
private void populateGroupSuggestions(int userId) {
    DefaultTableModel model = (DefaultTableModel) jTable2.getModel(); // Assuming jTable2 is for group suggestions
    model.setRowCount(0); // Clear the table before populating

    try {
        // Fetch group suggestions using GetGroupSuggestions
        GetGroupSuggestions groupSuggestionsFetcher = new GetGroupSuggestions(userId, mManager, gpManager);
        JSONArray suggestions = groupSuggestionsFetcher.suggestGroups(); // Fetch the group suggestions as a JSON array

        // Populate the table with group names from the JSON array
        Object[] rowData = new Object[1]; // Only 1 column for group name
        for (int i = 0; i < suggestions.length(); i++) {
            JSONObject suggestedGroup = suggestions.getJSONObject(i);

            // Print the group object to inspect its structure
            System.out.println(suggestedGroup.toString()); 

            // Use "name" instead of "groupName" based on the provided JSON structure
            String groupName = suggestedGroup.optString("name", "Unknown Group");
            rowData[0] = groupName; // Add the group name to the table
            model.addRow(rowData);
        }
    } catch (Exception e) {
        e.printStackTrace(); // Handle any exceptions that occur during the process
        JOptionPane.showMessageDialog(this, "Error fetching group suggestions.", "Error", JOptionPane.ERROR_MESSAGE);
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

        jScrollPane1 = new javax.swing.JScrollPane();
        PostTextArea = new javax.swing.JTextArea();
        Post = new javax.swing.JButton();
        AddImage = new javax.swing.JButton();
        ViewProfile = new javax.swing.JButton();
        ViewFriends = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        jList2 = new javax.swing.JList<>();
        Logout = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        postsScroll = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        SearchField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        CreateGroup = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        groupPostsScroll = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PostTextArea.setColumns(20);
        PostTextArea.setRows(5);
        PostTextArea.setText("Say Something . . .");
        jScrollPane1.setViewportView(PostTextArea);

        Post.setText("Post");
        Post.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PostActionPerformed(evt);
            }
        });

        AddImage.setText("Add Image");
        AddImage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddImageActionPerformed(evt);
            }
        });

        ViewProfile.setText("View Profile");
        ViewProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewProfileActionPerformed(evt);
            }
        });

        ViewFriends.setText("View Friends");
        ViewFriends.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewFriendsActionPerformed(evt);
            }
        });

        jScrollPane4.setViewportView(jList2);

        Logout.setText("Logout");
        Logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutActionPerformed(evt);
            }
        });

        scrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        javax.swing.GroupLayout postsScrollLayout = new javax.swing.GroupLayout(postsScroll);
        postsScroll.setLayout(postsScrollLayout);
        postsScrollLayout.setHorizontalGroup(
            postsScrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 728, Short.MAX_VALUE)
        );
        postsScrollLayout.setVerticalGroup(
            postsScrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 248, Short.MAX_VALUE)
        );

        scrollPane.setViewportView(postsScroll);

        jButton1.setText("Manage Friends");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        SearchField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchFieldActionPerformed(evt);
            }
        });

        jLabel1.setText("Search");

        CreateGroup.setText("Create a Group");
        CreateGroup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CreateGroupActionPerformed(evt);
            }
        });

        jButton2.setText("Notifications");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Friend Suggestions"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jTable1);

        jButton3.setText("Add Friend");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Group Suggestions"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(jTable2);

        jButton4.setText("Join Group");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout groupPostsScrollLayout = new javax.swing.GroupLayout(groupPostsScroll);
        groupPostsScroll.setLayout(groupPostsScrollLayout);
        groupPostsScrollLayout.setHorizontalGroup(
            groupPostsScrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 738, Short.MAX_VALUE)
        );
        groupPostsScrollLayout.setVerticalGroup(
            groupPostsScrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 177, Short.MAX_VALUE)
        );

        jScrollPane5.setViewportView(groupPostsScroll);

        jLabel2.setText("Posts Of Groups you are Member of");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(ViewProfile)
                                .addGap(70, 70, 70)
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(SearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(AddImage)
                                .addGap(65, 65, 65)
                                .addComponent(Post)
                                .addGap(46, 46, 46)
                                .addComponent(jButton2))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ViewFriends))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(CreateGroup))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()

                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(119, 119, 119)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Logout))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane5, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addGap(57, 57, 57))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))

                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(ViewFriends)
                        .addComponent(jButton1)
                        .addComponent(SearchField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel1))
                    .addComponent(ViewProfile))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                    .addComponent(CreateGroup)
                    .addComponent(jScrollPane1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AddImage)
                    .addComponent(Post)
                    .addComponent(jButton2))
                .addGap(18, 18, 18)
                .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)

                .addComponent(jLabel2)
                .addGap(10, 10, 10)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Logout)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButton3)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButton4)))
                .addGap(19, 19, 19))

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
        allposts.add(p);
        postManager.saveToFile(allposts);
        JOptionPane.showMessageDialog(this, "Post created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        //loadFriendsPosts(); 
    }//GEN-LAST:event_PostActionPerformed

   /* public void loadGroupPosts()
    {
        ArrayList<Post> posts=new ArrayList<>();
        for(int i=0; i<groups.size(); i++)
            if(userId==)
            
    }
    */
   
    
    
    
    public void loadFriendsPosts()
    {
        ArrayList<Post> p=new ArrayList<>();
        friendsArray=g.getFriends(userId);
        // Iterate through the array and access the 'username' attribute
        for (int i = 0; i < friendsArray.length(); i++) {
            JSONObject jsonObject = friendsArray.getJSONObject(i); // Access each object
            int id = jsonObject.getInt("userId"); // Extract the username
            //System.out.println("Username at index " + i + ": " + id);
            p = postManager.getPostOfUser(id);
        }
       
        
        postsScroll.setLayout(new BoxLayout(postsScroll, BoxLayout.Y_AXIS));
  for(Post post:p)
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
    /*public void loadAllposts(){
  //DefaultListModel <String> list=new DefaultListModel<>();
  
   ArrayList<Post> p=PostManager.readPosts();
   postsScroll.setLayout(new BoxLayout(postsScroll, BoxLayout.Y_AXIS));
  for(Post post:p)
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
       
  }*/
public void loadAllStories()
{
 DefaultListModel <String> list=new DefaultListModel<>();
  ArrayList<Stories> s=sManager.readStories();
  for(Stories stories :s){
      String content = stories.getContent().getContent();
        String timestamp = stories.getContent().getTimeStamp().toString();  // Get timestamp
        // Combine both content and timestamp into one string
        String displayText = content + " - " + timestamp;
        list.addElement(displayText);
        
      
      ImageIcon i =new ImageIcon(stories.getContent().getImage());
      //jLabel5.setIcon(i);
     jList2.setModel(list); 
    
}}
    
    private void AddImageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddImageActionPerformed
        // TODO add your handling code here:
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            image = fileChooser.getSelectedFile();
            imagePath = image.getAbsolutePath();
        }
    }//GEN-LAST:event_AddImageActionPerformed

    private void ViewProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewProfileActionPerformed
        // TODO add your handling code here:
        
        profileframe p = new profileframe(post,users,userId);
        p.setVisible(true);
    }//GEN-LAST:event_ViewProfileActionPerformed

    private void ViewFriendsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewFriendsActionPerformed
        // TODO add your handling code here:
        
        FriendFrame ff=new FriendFrame(this.userManager,userId);
        ff.setVisible(true);
          
    }//GEN-LAST:event_ViewFriendsActionPerformed

    private void LogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutActionPerformed
        // TODO add your handling code here:
        int logout=JOptionPane.showConfirmDialog(this,"Are you sure you want to logout?","Log Out",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
        if(logout==JOptionPane.YES_OPTION)
        {
        users.get(userId-1).setStatus("offline");
        uManager.saveUsersToFile(users);
        dispose();
       // System.exit(0);
        }      
    }//GEN-LAST:event_LogoutActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        FriendManagementFrame m=new FriendManagementFrame(userId);
        m.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void SearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchFieldActionPerformed
        // TODO add your handling code here:
        String username = SearchField.getText();  // Get the search 
        
        SearchResultsFrame sf= new SearchResultsFrame(this.userManager,userId,username,gpManager,postCounter);
        sf.setVisible(true);
    }//GEN-LAST:event_SearchFieldActionPerformed

    private void CreateGroupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CreateGroupActionPerformed
        // TODO add your handling code here:
       /*JPanel dialogPanel = new JPanel();
    dialogPanel.setLayout(new BoxLayout(dialogPanel, BoxLayout.Y_AXIS)); // Vertical layout

    // Create input fields and labels
    JLabel groupNameLabel = new JLabel("Group Name:");
    JTextField groupNameField = new JTextField();
    JLabel descriptionLabel = new JLabel("Description:");
    JTextField descriptionField = new JTextField();
    JLabel groupPictureLabel = new JLabel("Group Picture (optional):");
    JTextField groupPictureField = new JTextField();

    // Add components to the dialog panel
    dialogPanel.add(groupNameLabel);
    dialogPanel.add(groupNameField);
    dialogPanel.add(descriptionLabel);
    dialogPanel.add(descriptionField);
    dialogPanel.add(groupPictureLabel);
    dialogPanel.add(groupPictureField);
    int option = JOptionPane.showConfirmDialog(
        this,
        dialogPanel,
        "Create New Group",
        JOptionPane.OK_CANCEL_OPTION,
        JOptionPane.PLAIN_MESSAGE
    );

    if (option == JOptionPane.OK_OPTION) {
        String groupName = groupNameField.getText().trim();
        String description = descriptionField.getText().trim();
        String groupPicture = groupPictureField.getText().trim();

        // Validate inputs
        if (groupName.isEmpty() || description.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Group Name and Description are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
         // Automatically set the logged-in user as the primary admin
        GroupManager groupManager = new GroupManager(userManager);
        groupManager.loadGroupsFromFile(); // Load existing groups
         MemberManager memberManager = new MemberManager(groupManager); // Pass the groupManager to MemberManager
        groupManager.createGroup(groupName, description, groupPicture, userId,memberManager);
         // Retrieve the created group
        Group createdGroup = groupManager.getGroupByName(groupName);
         // Retrieve the created group and handle success or failure
        if (createdGroup != null) {
            JOptionPane.showMessageDialog(this, "Group '" + groupName + "' created successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to create the group.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }  */ //Example to see how to load the groups etc
new GroupCreationFrame(users,userId);        
    }//GEN-LAST:event_CreateGroupActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

//int userId,ArrayList<User> users,UserManager u        // TODO add your handling code here:
        Notifications n = new Notifications(userId,users,userManager,groups,gpManager);

        n.setVisible(true);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        int selectedRow = jTable1.getSelectedRow();

        if (selectedRow != -1) { // Check if a row is selected
            String username = (String) jTable1.getValueAt(selectedRow, 0);  // Get the selected username

            // Get the suggested user ID directly from the JSONArray (already populated with username and userId)
            GetFriendSuggestions friend = new GetFriendSuggestions(userId);
            JSONArray suggestions = friend.suggestFriends(); // Get friend suggestions as JSON array
            int friendUserId = -1;
            for (int i = 0; i < suggestions.length(); i++) {
                JSONObject suggestedUser = suggestions.getJSONObject(i);
                if (suggestedUser.getString("username").equals(username)) {
                    friendUserId = suggestedUser.getInt("userId");
                    break;
                }
            }

            if (friendUserId != -1) {
                SendRequest request = new SendRequest(userManager, userId, friendUserId); // Pass current user's ID
                request.addFriend(); // Call the method to add friend

                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.removeRow(selectedRow);  // Optionally remove the added friend from the table
                System.out.println("Friend request to " + username + " sent.");
            } else {
                System.out.println("User not found.");
            }
        } else {
            System.out.println("No row selected. Please select a friend request to send.");
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
         int selectedRow = jTable2.getSelectedRow(); // Get the selected row from the table

    if (selectedRow != -1) { // Check if a row is selected
        String groupName = (String) jTable2.getValueAt(selectedRow, 0); // Get the selected group name

        // Use GroupRequestsManager to send a join request
        try {
            // Create a new GroupRequestsManager instance (ensure it's initialized with proper params)
            GroupRequestsManager requestManager = new GroupRequestsManager(gpManager, new GetMemberRole(), userManager, this);

            // Send the join request
            requestManager.sendJoinRequest(userId, groupName);
             DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
                model.removeRow(selectedRow);
            // Inform the user that the request has been sent
            JOptionPane.showMessageDialog(this, "Join request sent for group: " + groupName, "Request Sent", JOptionPane.INFORMATION_MESSAGE);
            

        } catch (Exception e) {
            // Handle any errors that occur during the process
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred while sending the join request.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } else {
        JOptionPane.showMessageDialog(this, "Select a group to join", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_jButton4ActionPerformed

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
            java.util.logging.Logger.getLogger(NewsFeedFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(NewsFeedFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(NewsFeedFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(NewsFeedFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new NewsFeedFrame(userId, users).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddImage;
    private javax.swing.JButton CreateGroup;
    private javax.swing.JButton Logout;
    private javax.swing.JButton Post;
    private javax.swing.JTextArea PostTextArea;
    private javax.swing.JTextField SearchField;
    private javax.swing.JButton ViewFriends;
    private javax.swing.JButton ViewProfile;
    private javax.swing.JPanel groupPostsScroll;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JList<String> jList2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JPanel postsScroll;
    private javax.swing.JScrollPane scrollPane;
    // End of variables declaration//GEN-END:variables
}
