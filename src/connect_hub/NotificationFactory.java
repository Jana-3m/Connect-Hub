/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author USER
 */
public class NotificationFactory {
    public static Notification createNotification(String type, int notificationID, int user1, int user2, int groupID) {
        switch (type) {
            case "FriendRequest":
                return new FriendRequestNotification(notificationID, "FriendRequest", user1, user2);
            case "GroupActivity":
                return new GroupActivityNotification(notificationID,"GroupActivity", user1, user2,groupID);
            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}