/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author Kimo Store
 */

import java.time.LocalDate;
import org.json.JSONArray;
import org.json.JSONObject;

import org.json.JSONArray;
import org.json.JSONObject;

public class AcceptFriendRequest {
    private String requestFilePath = "friendRequests.json";
    private String friendsFilePath = "friendships.json";


    private final FriendRelationship relationship;

    public AcceptFriendRequest(String user1Id, String user2Id) {
        this.relationship = new FriendRelationship(user1Id, user2Id);
    }
    
    // Accept the friend request and add to friends list, removing from friend requests
    public void accept() {
        JSONArray requests = FileManager.readJsonFile(requestFilePath);

        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);
           System.out.println("Entered accpet-----");
            //if request has uer1 and user 2 and status as pending then add to friends and remove from friendRequest file
            if (request.optString("User1Id", "").equals(relationship.getUser2Id()) &&
                request.optString("User2Id", "").equals(relationship.getUser1Id()) &&
                request.optString("status", "").equals("Pending")) {
                System.out.println("found person --------------------");
                // Remove the pending request
                requests.remove(i);
                 System.out.println(requests);
                FileManager.writeJsonFile(requestFilePath, requests);
                 // Add the friendship to friends.json
                JSONObject friendship = relationship.toJson();
                FileManager.addJsonEntry(friendsFilePath, friendship);
                System.out.println("Friendship accepted between " + relationship.getUser1Id() + " and " + relationship.getUser2Id());
                return;
            }
        }
        System.out.println("No pending friend request found between " + relationship.getUser1Id() + " and " + relationship.getUser2Id());
    }
}
