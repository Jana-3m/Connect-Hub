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
public class Unblock {
    private UserManager userManager;
    private Relationship relationship;
    private String blockedFilePath = "blocked.json";

    public Unblock(UserManager userManager, int user1Id, int user2Id) {
        this.userManager = userManager;
        this.relationship = new Relationship(userManager.getUserById(user1Id), userManager.getUserById(user2Id));
    }

    public void unblock() {
        JSONArray blockedList = JsonFileManager.readJsonFile(blockedFilePath);

        for (int i = 0; i < blockedList.length(); i++) {
            JSONObject blocked = blockedList.getJSONObject(i);
            if (blocked.getInt("user1Id") == relationship.getUser1().getUserId() &&
                blocked.getInt("user2Id") == relationship.getUser2().getUserId()) {
                blockedList.remove(i);
                JsonFileManager.writeJsonFile(blockedFilePath, blockedList);
                System.out.println("User " + relationship.getUser2().getUsername() + " unblocked by " + relationship.getUser1().getUsername());
                return;
            }
        }
        System.out.println("No blocked user found to unblock.");
    }
}
