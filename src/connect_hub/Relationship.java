/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.time.LocalDate;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class Relationship {
    private User user1;
    private User user2;
    private LocalDate timeStamp;

    public Relationship(User user1, User user2) {
        this.user1 = user1;
        this.user2 = user2;
        this.timeStamp = LocalDate.now();
    }

    public User getUser1() {
        return user1;
    }

    public User getUser2() {
        return user2;
    }

    public LocalDate getTimeStamp() {
        return timeStamp;
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("user1Id", user1.getUserId());
        json.put("user2Id", user2.getUserId());
        json.put("timestamp", timeStamp.toString());
        return json;
    }
}
