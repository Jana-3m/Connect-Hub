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
public class UserSearch {
    private UserManager userManager;

    public UserSearch(UserManager userManager) {
        this.userManager = userManager;
    }

    public JSONArray searchUsersByUsername(String username, int currentUserId) {
        JSONArray usersArray = new JSONArray(); // JSON array to hold matching user details

        // Load all users
        ArrayList<User> allUsers = userManager.loadUsersList();

        if (allUsers == null || allUsers.isEmpty()) {
            System.out.println("Warning: No users available in UserManager.");
            return usersArray;
        }

        // Fetch the blocked users
        GetBlockedUsers blockedFetcher = new GetBlockedUsers(userManager);
        JSONArray blockedList = blockedFetcher.getBlockedUsers(currentUserId);

        // Fetch the friends of the current user
        GetFriendsList friendsFetcher = new GetFriendsList();
        JSONArray friendsList = friendsFetcher.getFriends(currentUserId);

        // Fetch pending friend requests
        GetRequests requestFetcher = new GetRequests(userManager);
        JSONArray receivedRequests = requestFetcher.getFriendRequests(currentUserId);

        // Iterate through all users and match the username
        for (User user : allUsers) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                boolean isBlocked = false;
                boolean isFriend = false;
                boolean isPendingReceived = false;
                boolean isPendingSent = false;

                // Check if the user is blocked
                for (int i = 0; i < blockedList.length(); i++) {
                    JSONObject blockedUser = blockedList.getJSONObject(i);
                    if (blockedUser.getInt("userId") == user.getUserId()) {
                        isBlocked = true;
                        break;
                    }
                }

                // Check if the user is a friend
                for (int i = 0; i < friendsList.length(); i++) {
                    JSONObject friend = friendsList.getJSONObject(i);
                    if (friend.getInt("userId") == user.getUserId()) {
                        isFriend = true;
                        break;
                    }
                }

                // Check if there is a pending request received
                for (int i = 0; i < receivedRequests.length(); i++) {
                    JSONObject request = receivedRequests.getJSONObject(i);
                    if (request.getInt("userId") == user.getUserId()) {
                        isPendingReceived = true;
                        break;
                    }
                }

                // Check if there is a pending request sent
                JSONArray sentRequests = requestFetcher.getFriendRequests(user.getUserId());
                for (int i = 0; i < sentRequests.length(); i++) {
                    JSONObject request = sentRequests.getJSONObject(i);
                    if (request.getInt("userId") == currentUserId) {
                        isPendingSent = true;
                        break;
                    }
                }

                // Add the user to the results if they are not blocked
                if (!isBlocked) {
                    JSONObject userJson = new JSONObject();
                    userJson.put("userId", user.getUserId());
                    userJson.put("email", user.getEmail());
                    userJson.put("username", user.getUsername());
                    userJson.put("dateOfBirth", user.getDateOfBirth().toString());
                    userJson.put("status", user.getStatus());

                    // Determine friend status
                    if (isFriend) {
                        userJson.put("friendStatus", "Friend");
                    } else if (isPendingReceived) {
                        userJson.put("friendStatus", "Pending Received");
                    } else if (isPendingSent) {
                        userJson.put("friendStatus", "Pending Sent");
                    } else {
                        userJson.put("friendStatus", "Not Friend");
                    }

                    usersArray.put(userJson); // Add user details to JSON array
                }
            }
        }

        return usersArray; // Return JSON array of matching users
    }
}
