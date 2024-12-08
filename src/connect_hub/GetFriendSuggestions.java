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
public class GetFriendSuggestions {
    private int currentUserId;
    private String usersFilePath = "Users.json";
    private String friendsFilePath = "friendships.json";
    private String blockedFilePath = "blocked.json";
    private String friendRequestsPath = "friendRequests.json";

    public GetFriendSuggestions(int currentUserId) {
        this.currentUserId = currentUserId;
    }

    public JSONArray suggestFriends() {
        JSONArray suggestionsArray = new JSONArray();

        try {
            JSONArray users = JsonFileManager.readJsonFile(usersFilePath);
            JSONArray friends = JsonFileManager.readJsonFile(friendsFilePath);
            JSONArray blocked = JsonFileManager.readJsonFile(blockedFilePath);
            JSONArray requested = JsonFileManager.readJsonFile(friendRequestsPath);

            for (int i = 0; i < users.length(); i++) {
                JSONObject potentialFriend = users.getJSONObject(i);
                int potentialFriendId = potentialFriend.getInt("userId");

                if (potentialFriendId == currentUserId) continue;

                boolean isFriend = false;
                for (int j = 0; j < friends.length(); j++) {
                    JSONObject friend = friends.getJSONObject(j);
                    if ((friend.getInt("user1Id") == currentUserId && friend.getInt("user2Id") == potentialFriendId) ||
                        (friend.getInt("user2Id") == currentUserId && friend.getInt("user1Id") == potentialFriendId)) {
                        isFriend = true;
                        break;
                    }
                }
                if (isFriend) continue;

                boolean isBlocked = false;
                for (int k = 0; k < blocked.length(); k++) {
                    JSONObject block = blocked.getJSONObject(k);
                    if ((block.getInt("user1Id") == currentUserId && block.getInt("user2Id") == potentialFriendId) ||
                        (block.getInt("user2Id") == currentUserId && block.getInt("user1Id") == potentialFriendId)) {
                        isBlocked = true;
                        break;
                    }
                }
                if (isBlocked) continue;

                boolean isRequested = false;
                for (int j = 0; j < requested.length(); j++) {
                    JSONObject request = requested.getJSONObject(j);
                    if ((request.getInt("user1Id") == currentUserId && request.getInt("user2Id") == potentialFriendId)||(request.getInt("user2Id") == currentUserId && request.getInt("user1Id") == potentialFriendId)) {
                        isRequested = true;
                        break;
                    }
                }
                if (isRequested) continue;

                // Add potential friend to the suggestions array
                suggestionsArray.put(potentialFriend);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return suggestionsArray;
    }
}
