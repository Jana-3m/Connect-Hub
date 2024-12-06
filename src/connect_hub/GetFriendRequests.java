/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author Kimo Store
 */

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;

public class GetFriendRequests {
    private final String friendRequestsFilePath = "friendRequests.json";

    public ArrayList<String> getFriendRequests(String userId) {
        ArrayList<String> friendRequests = new ArrayList<>();
        JSONArray requests = FileManager.readJsonFile(friendRequestsFilePath);

        for (int i = 0; i < requests.length(); i++) {
            JSONObject request = requests.getJSONObject(i);

            // Check if the user is the recipient of the pending friend request
            if (request.optString("User2Id", "").equals(userId) && request.optString("status", "").equals("Pending")) {
                friendRequests.add(request.optString("User1Id", ""));
            }
        }

        return friendRequests; // Return the list of friend requests
    }
}
