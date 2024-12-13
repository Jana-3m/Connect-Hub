/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class SendRequest {
    private Relationship relationship;
    private String requestFilePath = "friendRequests.json";

    public SendRequest(UserManager userManager, int user1Id, int user2Id) {
        this.relationship = new Relationship(userManager.getUserById(user1Id), userManager.getUserById(user2Id));
    }

    public void addFriend() {
    // Step 1: Check if the users are already friends
    JSONArray friendships = JsonFileManager.readJsonFile("friendships.json");
    for (int i = 0; i < friendships.length(); i++) {
        JSONObject friendship = friendships.getJSONObject(i);
        int user1Id = friendship.getInt("user1Id");
        int user2Id = friendship.getInt("user2Id");

        if ((user1Id == relationship.getUser1().getUserId() && user2Id == relationship.getUser2().getUserId()) ||
            (user1Id == relationship.getUser2().getUserId() && user2Id == relationship.getUser1().getUserId())) {
            System.out.println("These users are already friends.");
            return; // Exit the method to prevent sending a duplicate friend request
        }
    }

    // Step 2: Check if a friend request already exists
    JSONArray friendRequests = JsonFileManager.readJsonFile(requestFilePath);
    for (int i = 0; i < friendRequests.length(); i++) {
        JSONObject existingRequest = friendRequests.getJSONObject(i);
        int senderId = existingRequest.getInt("user1Id");
        int receiverId = existingRequest.getInt("user2Id");

        if ((senderId == relationship.getUser1().getUserId() && receiverId == relationship.getUser2().getUserId()) ||
            (senderId == relationship.getUser2().getUserId() && receiverId == relationship.getUser1().getUserId())) {
            System.out.println("A friend request already exists between these users.");
            return; // Exit the method to prevent sending a duplicate request
        }
    }

    // Step 3: Send the friend request
    JSONObject request = relationship.toJson();
    request.put("status", "Pending");
    JsonFileManager.addJsonEntry(requestFilePath, request);
    System.out.println("Friend request sent from " + relationship.getUser1().getUsername() +
                       " to " + relationship.getUser2().getUsername());
}

}

