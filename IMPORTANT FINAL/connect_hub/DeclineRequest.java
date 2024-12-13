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
public class DeclineRequest {
    
    private String requestFilePath = "friendRequests.json";
    private Relationship relationship;

    public DeclineRequest(UserManager userManager, int user1Id, int user2Id) {
        this.relationship = new Relationship(userManager.getUserById(user1Id), userManager.getUserById(user2Id));
    }

    public void declineRequest() {
        JSONArray requests = JsonFileManager.readJsonFile(requestFilePath);

        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);

            if (request.getInt("user1Id") == relationship.getUser1().getUserId() &&
                request.getInt("user2Id") == relationship.getUser2().getUserId()) {
                requests.remove(i);
                JsonFileManager.writeJsonFile(requestFilePath, requests);
                System.out.println("Friend request successfully removed between " + relationship.getUser1().getUsername() +
                                   " and " + relationship.getUser2().getUsername());
                return;
            }
        }
        System.out.println("Could not find request between " + relationship.getUser1().getUsername() +
                           " and " + relationship.getUser2().getUsername());
    }
}
