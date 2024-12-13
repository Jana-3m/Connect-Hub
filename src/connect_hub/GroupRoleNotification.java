/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author HP
 */
public class GroupRoleNotification extends Notification {
   int groupID; 
    public GroupRoleNotification(int notificationID, String type, int user1, int user2,int groupID) {
        super(notificationID, type, user1, user2);
        setGroupID(groupID);
       
    }
    
    public void setGroupID(int groupID)
    {
        this.groupID=groupID;
    }

    public int getGroupID()
    {
        return groupID;
    }

}
