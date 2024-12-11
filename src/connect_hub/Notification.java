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
public class Notification {

    private int notificationID;
    private String type;
    private int user1; // sender
    private int user2; // receiver
    private boolean seen;
    public Notification(int notificationID, String type, int user1, int user2) {
        setNotificationID(notificationID);
        setType(type);
        setUser1(user1);
        setUser2(user2);
      this.seen=false;
    }
    public void setNotificationID(int notificationID) {
        this.notificationID = notificationID;
    }

    public void setType(String Type) {
        this.type = type;
    }

    public void setUser1(int user1) {
        this.user1 = user1;
    }

    public void setUser2(int user2) {
        this.user2 = user2;
    }

    public int getNotificationID() {
        return notificationID;
    }

    public String getType() {
        return type;
    }

    public int getUser1() {
        return user1;
    }

    public int getUser2() {
        return user2;
    }
    
    public void isSeen(boolean seen)
    {
        seen=true;
    }
    public boolean getSeen()
    {
        return seen;
    }
    public void saveToFile(JSONObject j) {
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
    }
    
}
