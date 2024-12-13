/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author USER
 */
public class NotificationManager {

    public static ArrayList<Notification> notification = new ArrayList<>();
    public Notification n;

    public NotificationManager(ArrayList<Notification> notification) {
        
        this.notification = notification;
    }

    public void saveNotification() {
        try {
            String fileName = "Notifications.json";
            JSONArray jsonArray = new JSONArray();
            for (Notification n : notification) {
                JSONObject j = new JSONObject();
                j.put("notificationID", n.getNotificationID());
                j.put("type", n.getType());
                j.put("user1", n.getUser1());
                j.put("user2", n.getUser2());
                j.put("seen", n.getSeen());
                j.put("date", n.getDate().toString());
                if (n instanceof GroupActivityNotification) {
                    GroupActivityNotification grp = (GroupActivityNotification) n;
                    j.put("groupID", grp.getGroupID());
                } else if (n instanceof GroupPostNotification) {
                    GroupPostNotification post = (GroupPostNotification) n;
                    j.put("groupID", post.getGroupID());
                    j.put("postID", post.postID);
                }else if(n instanceof GroupRoleNotification){
                    GroupRoleNotification role=(GroupRoleNotification) n;
                    j.put("groupID", role.getGroupID());
                }
                jsonArray.put(j);
                Files.write(Paths.get(fileName), jsonArray.toString().getBytes());

            }
        } catch (IOException ex) {
            //Logger.getLogger(notificationManager.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public ArrayList<Notification> readNotifications() {

        try {
            String json = new String(Files.readAllBytes(Paths.get("Notifications.json")));
            JSONArray nArray = new JSONArray(json);

            for (int i = 0; i < nArray.length(); i++) {
                JSONObject Json = nArray.getJSONObject(i);
                int notificationID = Json.getInt("notificationID");
                int user1 = Json.getInt("user1");
                int user2 = Json.getInt("user2");
                boolean seen = Json.getBoolean("seen");
                String date = Json.getString("date");
                String type = Json.getString("type");
                Notification n = null;
                if ("GroupActivity".equals(type)) {
                    int groupID = Json.getInt("groupID");
                    //int notificationID, String type,int user1, int user2,int groupID
                    n = new GroupActivityNotification(notificationID, "GroupActivity", user1, user2, groupID);
                } else if ("GroupPost".equals(type)) {
                    int groupID = Json.getInt("groupID");
                    int postID = Json.getInt("postID");
                    //nt notificationID, String type, int user1, int user2,int groupID,String postID)
                    n = new GroupPostNotification(notificationID, "GroupPost", user1, user2, groupID, postID);
                }else if("GroupRole".equals(type)){
                   
                 int groupID = Json.getInt("groupID");   
                 n = new GroupRoleNotification(notificationID, "GroupRole", user1, user2, groupID);   
                    
                    
                    
                }
               
                else {
                    //int notificationID, String type, int user1, int user2
                    n = new Notification(notificationID, "FriendRequest", user1, user2);
                }
                if (n != null) {
                    notification.add(n);

                }
            }
        } catch (IOException ex) {

        }
        return notification;

    }
    /*public void saveToFile() {
        JSONObject jsonFile = new JSONObject();
        jsonFile.put("notificationID", notificationID);
        jsonFile.put("type", type);
        jsonFile.put("user1", user1);
        jsonFile.put("user2", user2);
        jsonFile.put("seen", seen);
        try (FileWriter fileWriter = new FileWriter("Notifications.json", true)) {
            fileWriter.write(jsonFile.toString());
        } catch (IOException e) {
            System.err.println("Error saving notification to file: " + e.getMessage());
        }
    }*/

 /*public void saveToFile(ArrayList<Post> allposts) {
    String fileName = "posts.json";
    JSONArray postArray = new JSONArray();
    
    for (Post post : allposts) {
        JSONObject j = new JSONObject();
      
        Content content = post.getContent();
        
        j.put("content", content.getContent());
        j.put("authorId", content.getAuthorId());
        j.put("contentId", content.getContentId());
        j.put("image", content.getImage());
        j.put("date", content.getTimeStamp().toString());
        
        postArray.put(j);  
    }
    
    try {
        FileWriter writer = new FileWriter(fileName);
        writer.write(postArray.toString(6)); 
        writer.close();
    } catch (IOException e) {
        System.out.println("Error saving post to file: " + e.getMessage());
    }
}

     */
}
