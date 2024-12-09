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
public class GetBlockedUsers {
    private String blockedFilePath = "blocked.json";
    private UserManager userManager;

    public GetBlockedUsers(UserManager userManager) {
        this.userManager = userManager;
    }

    public JSONArray getBlockedUsers(int userId) {
        JSONArray blockedUsersArray = new JSONArray();  // The JSON array to hold blocked user objects
        JSONArray blockedList = JsonFileManager.readJsonFile(blockedFilePath);  // Load blocked users data

        for (int i = 0; i < blockedList.length(); i++) {
            JSONObject block = blockedList.getJSONObject(i);

            // Check if the user is the one who blocked someone
            if (block.getInt("user1Id") == userId) {
                int blockedUserId = block.getInt("user2Id");

                // Retrieve the blocked user details
                User blockedUser = userManager.getUserById(blockedUserId);
                if (blockedUser != null) {
                    // Create a JSON object for the blocked user
                    JSONObject blockedUserJson = new JSONObject();
                    blockedUserJson.put("userId", blockedUser.getUserId());
                    blockedUserJson.put("username", blockedUser.getUsername()); // Add username here
                    blockedUserJson.put("status", blockedUser.getStatus());
                    blockedUsersArray.put(blockedUserJson);  // Add the blocked user JSON object to the array
                }
            }
        }

        return blockedUsersArray;  // Return the array of blocked users in JSON format
    }
}

