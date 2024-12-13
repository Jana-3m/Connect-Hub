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
import java.util.List;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

public class GetBlockedList {
    private final String blockedFilePath = "blocked.json";

    public ArrayList<String> getBlockedUsers(String userId) {
        ArrayList<String> blockedUsers = new ArrayList<>();
        JSONArray blockedList = FileManager.readJsonFile(blockedFilePath);

        for (int i = 0; i < blockedList.length(); i++) {
            JSONObject blockingUser = blockedList.getJSONObject(i);

            // Check if the user is the one who blocked someone
            if (blockingUser.optString("User1Id", "").equals(userId)) {
                blockedUsers.add(blockingUser.optString("User2Id", ""));
            }
        }

        return blockedUsers; // Return the list of blocked users
    }
}

