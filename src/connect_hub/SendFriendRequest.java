/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */


import java.io.IOException;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;

import org.json.JSONArray;
import org.json.JSONObject;

public class SendFriendRequest {
    private FriendRelationship relationship;
    private String requestFilePath="friendRequests.json";
    public SendFriendRequest(String user1Id, String user2Id) {
        this.relationship = new FriendRelationship(user1Id, user2Id);
    }
    
    public void addFriend() {
        // Generate the JSON object for the friend request
        JSONObject request = relationship.toJson();  // This includes user1Id, user2Id, and timestamp
        request.put("status", "Pending");  // Add status field
        System.out.println("Generated Friend Request JSON: " + request.toString()); // Debug output
        FileManager.addJsonEntry(requestFilePath, request);  // Add the request to the file
        System.out.println("Friend request sent from " + relationship.getUser1Id() + " to " + relationship.getUser2Id());
    }

    

}

