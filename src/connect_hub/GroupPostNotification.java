/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author USER
 */
public class GroupPostNotification extends Notification {
    int postID;
    int groupID;
    public GroupPostNotification(int notificationID, String type, int user1, int user2, int groupID, int postID) {
        super(notificationID, type, user1, user2);
        setGroupID(groupID);
        setPostID(postID);
    }
    
    public void setGroupID(int groupID)
    {
        this.groupID=groupID;
    }
    public void setPostID(int postID)
    {
        this.postID=postID;
    }
    public int getGroupID()
    {
        return groupID;
    }
    public int getPostID()
    {
        return postID;
    }   
}
