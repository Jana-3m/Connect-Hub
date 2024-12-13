/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author Kimo Store
 */

import java.io.IOException;
import java.time.LocalDate;
import java.util.Date;

import org.json.JSONArray;
import org.json.JSONObject;

import org.json.JSONObject;

import org.json.JSONObject;

public class Block {
    private String blockedFilePath = "blocked.json"; // File for storing blocked relationships
    private String friendsFilePath = "friendships.json"; // File for storing friendships
    private FriendRelationship relationship;

    public Block(String user1Id, String user2Id) {
        this.relationship = new FriendRelationship(user1Id, user2Id);
    }

    public void block() {
        try {

            // Step 2: Add the blocked relationship to blocked.json
            JSONObject block = relationship.toJson();
            FileManager.addJsonEntry(blockedFilePath, block);
             
            // Step 3: Remove the friendship using RemoveFriendImp
            RemoveFriend removeFriend = new RemoveFriend();
            removeFriend.remove(relationship.getUser1Id(), relationship.getUser2Id());
            DeclineFriendRequest decline=new DeclineFriendRequest(relationship.getUser1Id(), relationship.getUser2Id());
            decline.declineRequest();

            // Step 4: Log success
            System.out.println("User " + relationship.getUser2Id() + " blocked by " + relationship.getUser1Id());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
        
}

