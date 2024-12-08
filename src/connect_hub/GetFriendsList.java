/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class GetFriendsList {
    private String friendsFilePath = "friendships.json";
    private UserManager userManager;

    public GetFriendsList() {
        this.userManager = new UserManager(new ArrayList<>());
        this.userManager.getUsers().addAll(userManager.loadUsersList());
    }

    public JSONArray getFriends(int userId) {
        JSONArray friendsArray = new JSONArray();  // The JSON array to hold friend objects
        JSONArray friendships = JsonFileManager.readJsonFile(friendsFilePath);  // Load friendship data

        for (int i = 0; i < friendships.length(); i++) {
            JSONObject friendship = friendships.getJSONObject(i);

            int friendId = -1;
            if (friendship.getInt("user1Id") == userId) {
                friendId = friendship.getInt("user2Id");
            } else if (friendship.getInt("user2Id") == userId) {
                friendId = friendship.getInt("user1Id");
            }

            if (friendId != -1) {
                // Retrieve the friend user details
                User friendUser = userManager.getUserById(friendId);
                if (friendUser != null) {
                    // Create a JSON object for each friend
                    JSONObject friendJson = new JSONObject();
                    friendJson.put("userId", friendUser.getUserId());
                    friendJson.put("username", friendUser.getUsername()); // Add username here
                    friendJson.put("status", friendUser.getStatus());
                    friendsArray.put(friendJson);  // Add the friend JSON object to the array
                }
            }
        }

        return friendsArray;  // Return the array of friends in JSON format
    }
}
