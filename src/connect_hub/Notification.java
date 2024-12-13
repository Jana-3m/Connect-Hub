/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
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
    private LocalDate date;
    public Notification(int notificationID, String type, int user1, int user2) {
        setNotificationID(notificationID);
        setType(type);
        setUser1(user1);
        setUser2(user2);
      setSeen(false);
      setDate(LocalDate.now());
    }
    public void setNotificationID(int notificationID) {
        this.notificationID = notificationID;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUser1(int user1) {
        this.user1 = user1;
    }

    public void setUser2(int user2) {
        this.user2 = user2;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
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
    
    public void setSeen(boolean seen)
    {
        this.seen=seen;
    }
    public boolean getSeen()
    {
        return seen;
    }
    
    
}
