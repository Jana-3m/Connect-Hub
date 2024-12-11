/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.io.FileWriter;
import java.io.IOException;
import org.json.JSONObject;

/**
 *
 * @author USER
 */
public class GroupActivityNotification extends Notification {
    int groupID;
    public GroupActivityNotification (int notificationID, String type,int user1, int user2,int groupID)
    {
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
    @Override
     public void saveToFile(JSONObject j) {
        JSONObject jsonFile = new JSONObject();
        jsonFile.put("notificationID", super.getNotificationID());
        jsonFile.put("type", super.getType());
        jsonFile.put("user1", super.getUser1());
        jsonFile.put("user2", super.getUser2());
        jsonFile.put("seen", super.getSeen());
        jsonFile.put("groupID", groupID);
        try (FileWriter fileWriter = new FileWriter("Notifications.json", true)) {
            fileWriter.write(jsonFile.toString());
        } catch (IOException e) {
            System.err.println("Error saving notification to file: " + e.getMessage());
        }
    }
}
            

