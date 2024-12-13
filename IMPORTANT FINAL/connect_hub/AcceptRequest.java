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
public class AcceptRequest {
    private String requestFilePath = "friendRequests.json";
    private String friendsFilePath = "friendships.json";
    private Relationship relationship;

    public AcceptRequest(UserManager userManager, int user1Id, int user2Id) {
        this.relationship = new Relationship(userManager.getUserById(user1Id), userManager.getUserById(user2Id));
    }

    public void accept() {
        JSONArray requests = JsonFileManager.readJsonFile(requestFilePath);

        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);
            if (request.getInt("user2Id") == relationship.getUser2().getUserId() &&
                request.getInt("user1Id") == relationship.getUser1().getUserId() &&
                request.getString("status").equals("Pending")) {
                requests.remove(i);
                JsonFileManager.writeJsonFile(requestFilePath, requests);

                JSONObject friendship = relationship.toJson();
                JsonFileManager.addJsonEntry(friendsFilePath, friendship);
                System.out.println("Friendship accepted between " + relationship.getUser1().getUsername() +
                                   " and " + relationship.getUser2().getUsername());
                return;
            }
        }
        System.out.println("No pending friend request found between " + relationship.getUser1().getUsername() +
                           " and " + relationship.getUser2().getUsername());
    }
}