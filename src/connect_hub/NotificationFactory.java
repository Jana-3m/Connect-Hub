/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.util.ArrayList;

/**
 *
 * @author USER
 */
public class NotificationFactory {
   static ArrayList<Notification> notf = new ArrayList<>();
     static NotificationManager n= new NotificationManager(notf);
    public static void createNotification(String type, int notificationID, int user1, int user2) {
    if (type.equals("FriendRequest")) {
         notf.add(new FriendRequestNotification(notificationID, "FriendRequest", user1, user2));
        n.saveNotification();
    } else {
        throw new IllegalArgumentException("Invalid notification type for this method: " + type);
    }
}

public static void createNotification(String type, int notificationID, int user1, int user2, int groupID) {
    if (type.equals("GroupActivity")) {
        notf.add(new GroupActivityNotification(notificationID, "GroupActivity", user1, user2, groupID));
         n.saveNotification();
    } else {
        throw new IllegalArgumentException("Invalid notification type for this method: " + type);
    }
}
public static void createNotification(String type, int notificationID, int user1, int user2, int groupID, int postID)
{
    if (type.equals("GroupPost")) {
        notf.add(new GroupPostNotification(notificationID, "GroupPost", user1, user2, groupID, postID));
        n.saveNotification();
    } else {
        throw new IllegalArgumentException("Invalid notification type for this method: " + type);
    }
}
public static void createNotification(String type, String notificationId, int user1, int user2, int groupID) {
    if (type.equals("GroupRole")) {
       int notificationID = Integer.parseInt(notificationId);
        notf.add(new GroupRoleNotification(notificationID, "GroupRole", user1, user2, groupID));
         n.saveNotification();
    } else {
        throw new IllegalArgumentException("Invalid notification type for this method: " + type);
    }
}
}