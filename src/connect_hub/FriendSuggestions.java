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
import java.util.ArrayList;
import java.util.Date;

import org.json.JSONArray;
import org.json.JSONObject;

public class FriendSuggestions{
private String currentUserId; // Current user's ID
    private String usersFilePath = "users.json";
    private String friendsFilePath = "friendships.json";
    private String blockedFilePath = "blocked.json";

    /**
     * Constructor that initializes with the current user's ID.
     * 
     * @param currentUserId The current user's ID.
     */
    public FriendSuggestions(String currentUserId) {
        this.currentUserId = currentUserId; // Set the current user's ID
    }

    /**
     * This method generates a list of friend suggestions for the current user based on the users who are not 
     * already friends or blocked.
     * 
     * @return An ArrayList of user IDs who are suggested as friends.
     */
    public ArrayList<String> suggestFriends() {
        
        ArrayList<String> suggestions = new ArrayList<>();

        try {
            // Read the data files (users, friends, blocked)
            JSONArray users = FileManager.readJsonFile(usersFilePath);
            JSONArray friends = FileManager.readJsonFile(friendsFilePath);
            JSONArray blocked = FileManager.readJsonFile(blockedFilePath);

            // Iterate through all the users
            for (int i = 0; i < users.length(); i++) {
                String potentialFriendId = users.getJSONObject(i).getString("userId");

                // Skip the current user
                if (potentialFriendId.equals(currentUserId)) {
                    continue;
                }

                // Check if the user is already a friend
                boolean isFriend = false;
                for (int j = 0; j < friends.length(); j++) {
                    JSONObject friend = friends.getJSONObject(j);
                    if ((friend.getString("User1Id").equals(currentUserId) && friend.getString("User2Id").equals(potentialFriendId)) ||
                        (friend.getString("User2Id").equals(currentUserId) && friend.getString("User1Id").equals(potentialFriendId))) {
                        isFriend = true;
                        break;
                    }
                }
                // Skip if already a friend
                if (isFriend) {
                    continue;
                }

                // Check if the user is blocked
                boolean isBlocked = false;
                for (int k = 0; k < blocked.length(); k++) {
                    JSONObject block = blocked.getJSONObject(k);
                    if ((block.getString("User1Id").equals(currentUserId) && block.getString("User2Id").equals(potentialFriendId)) ||
                        (block.getString("User2Id").equals(currentUserId) && block.getString("User1Id").equals(potentialFriendId))) {
                        isBlocked = true;
                        break;
                    }
                }
                // Skip if blocked
                if (isBlocked) {
                    continue;
                }

                // Add to suggestions list if neither a friend nor blocked
                suggestions.add(potentialFriendId);
            }

        } catch (Exception e) {
            e.printStackTrace(); // Print any error to help with debugging
        }

        return suggestions; // Return the list of suggested friends
    }
}