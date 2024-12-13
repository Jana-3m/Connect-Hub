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
public class GetRequests {
    private String friendRequestsFilePath = "friendRequests.json";
    private UserManager userManager;

    public GetRequests(UserManager userManager) {
        this.userManager = userManager;
    }

    public JSONArray getFriendRequests(int userId) {
        JSONArray friendRequestsArray = new JSONArray();  // The JSON array to hold friend request objects
        JSONArray requests = JsonFileManager.readJsonFile(friendRequestsFilePath);  // Load friend request data

        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);

            // Check if the user is the recipient of the request
            if (request.getInt("user2Id") == userId && "Pending".equals(request.optString("status", ""))) {
                int senderId = request.getInt("user1Id");
                
                // Retrieve the sender user details
                User senderUser = userManager.getUserById(senderId);
                if (senderUser != null) {
                    // Create a JSON object for the sender
                    JSONObject senderJson = new JSONObject();
                    senderJson.put("userId", senderUser.getUserId());
                    senderJson.put("username", senderUser.getUsername()); // Add username here
                    senderJson.put("status", senderUser.getStatus());
                    friendRequestsArray.put(senderJson);  // Add the sender JSON object to the array
                }
            }
        }

        return friendRequestsArray;  // Return the array of friend requests in JSON format
    }
}
