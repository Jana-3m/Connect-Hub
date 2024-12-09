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
        ArrayList<User> loadedUsers = userManager.loadUsersList();
        if (loadedUsers != null && !loadedUsers.isEmpty()) {
            this.userManager.getUsers().addAll(loadedUsers);
        } else {
            System.out.println("Warning: No users loaded into UserManager.");
        }
    }

    public JSONArray getFriends(int userId) {
        JSONArray friendsArray = new JSONArray(); // The JSON array to hold friend objects
        JSONArray friendships = JsonFileManager.readJsonFile(friendsFilePath); // Load friendship data

        if (friendships == null || friendships.isEmpty()) {
            System.out.println("Warning: Friendships data is empty or null.");
            return friendsArray; // Return an empty array
        }

        for (int i = 0; i < friendships.length(); i++) {
            JSONObject friendship = friendships.getJSONObject(i);

            int friendId = -1;
            if (friendship.optInt("user1Id", -1) == userId) {
                friendId = friendship.optInt("user2Id", -1);
            } else if (friendship.optInt("user2Id", -1) == userId) {
                friendId = friendship.optInt("user1Id", -1);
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
                    friendsArray.put(friendJson); // Add the friend JSON object to the array
                } else {
                    System.out.println("Warning: Friend with ID " + friendId + " not found in UserManager.");
                }
            }
        }

        return friendsArray; // Return the array of friends in JSON format
    }
}