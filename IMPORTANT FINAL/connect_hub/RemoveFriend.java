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
public class RemoveFriend {
    private FriendRelationship relationship;

    
    public void remove(String user1ID, String user2ID) {
        // Initialize the relationship object
        this.relationship = new FriendRelationship(user1ID, user2ID);

        // Remove from friendships.json (friendship list)
        JSONArray friendships = FileManager.readJsonFile("friendships.json");
        for (int i = 0; i < friendships.length(); i++) {
            JSONObject friendship = friendships.getJSONObject(i);
            System.out.println("entered remove ");

            // Use optString to handle missing keys gracefully
            String user1 = friendship.optString("user1Id", "");
            String user2 = friendship.optString("user2Id", "");

            if ((user1.equals(user1ID) && user2.equals(user2ID)) ||
                (user1.equals(user2ID) && user2.equals(user1ID))) {
                System.out.println("found user");
                friendships.remove(i);//remove
                System.out.println("success remove");
                break;
            }
        }
        FileManager.writeJsonFile("friendships.json", friendships);
        System.out.println("Friendship removed between " + user1ID + " and " + user2ID);
    }
}
