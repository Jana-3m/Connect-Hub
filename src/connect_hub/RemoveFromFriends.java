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
public class RemoveFromFriends {
    private UserManager userManager;

    public RemoveFromFriends(UserManager userManager) {
        this.userManager = userManager;
    }

    public void remove(int user1Id, int user2Id) {
        Relationship relationship = new Relationship(userManager.getUserById(user1Id), userManager.getUserById(user2Id));

        JSONArray friendships = JsonFileManager.readJsonFile("friendships.json");
        for (int i = 0; i < friendships.length(); i++) {
            JSONObject friendship = friendships.getJSONObject(i);

            if ((friendship.getInt("user1Id") == user1Id && friendship.getInt("user2Id") == user2Id) ||
                (friendship.getInt("user2Id") == user1Id && friendship.getInt("user1Id") == user2Id)) {
                friendships.remove(i);
                break;
            }
        }
        JsonFileManager.writeJsonFile("friendships.json", friendships);
        System.out.println("Friendship removed between " + relationship.getUser1().getUsername() + " and " + relationship.getUser2().getUsername());
    }
}