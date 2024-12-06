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
public class GetFriends {
    private String friendsFilePath = "friendships.json";

   
    public ArrayList<String> getFriends(String userId) {
        ArrayList<String> friends = new ArrayList<>();
        JSONArray friendships = FileManager.readJsonFile(friendsFilePath);

        for (int i = 0; i < friendships.length(); i++) {
            JSONObject friendship = friendships.getJSONObject(i);

            // Check if the user is part of the friendship in the friendshipFile
            if (friendship.optString("User1Id", "").equals(userId)) {
                friends.add(friendship.optString("User2Id", ""));
            } else if (friendship.optString("User2Id", "").equals(userId)) {
                friends.add(friendship.optString("User1Id", ""));
            }
        }

        return friends; // Return the list of friends
    }
}
