package connect_hub;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.json.JSONObject;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Kimo Store
 */
public class Relationship {
    String user1Id;
    String user2Id;
    public Relationship(String user1Id, String user2Id, LocalDate timeStamp) {
        this.user1Id = user1Id;
        this.user2Id = user2Id;
        this.timeStamp = timeStamp;
    }
    LocalDate timeStamp;

    public String getUser1Id() {
        return user1Id;
    }

    public String getUser2Id() {
        return user2Id;
    }

    public LocalDate getTimeStamp() {
        return timeStamp;
    }

    public void setUser1Id(String user1Id) {
        this.user1Id = user1Id;
    }

    public void setUser2Id(String user2Id) {
        this.user2Id = user2Id;
    }

    public void setTimeStamp(LocalDate timeStamp) {
        this.timeStamp = timeStamp;
    }
     public String dateToStringFormat(LocalDate timeStamp)  //resolving inaccessible object Exception
    {
        DateTimeFormatter f=DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return timeStamp.format(f);
    }
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("User1Id", user1Id);
        json.put("User2Id", user2Id);
        json.put("timestamp", dateToStringFormat(timeStamp)); // Store the formatted date
        return json;
    }
}
