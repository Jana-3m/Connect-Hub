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
public class DeclineFriendRequest {
    String requestFilePath = "friendRequests.json";
    private FriendRelationship relationship;

    public DeclineFriendRequest(String user1Id, String user2Id) {
        this.relationship = new FriendRelationship(user1Id, user2Id);
    }
    
    // Remove a pending friend request from the friendRequests.json file
    public void declineRequest() {
        JSONArray requests = FileManager.readJsonFile(requestFilePath);

        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);
                System.out.println("remove : "+ request.optString("user1Id", "") + request.optString("user2Id", ""));
                
            if (request.optString("User1Id", "").equals(relationship.getUser1Id()) &&request.optString("User2Id", "").equals(relationship.getUser2Id())) {
                requests.remove(i);
                FileManager.writeJsonFile(requestFilePath, requests);
                System.out.println("Friend request successfully removed between " + relationship.getUser1Id() + " and " + relationship.getUser2Id());
                return;
            }
        }
        System.out.println(" Couldnt find Request between " + relationship.getUser1Id() + " and " + relationship.getUser2Id());
    }
}
