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
public class BlockUser {
    private String blockedFilePath = "blocked.json";
    private String friendsFilePath = "friendships.json";
    private Relationship relationship;
    private UserManager userManager;

    public BlockUser(UserManager userManager, int user1Id, int user2Id) {
        this.userManager = userManager;
        this.relationship = new Relationship(userManager.getUserById(user1Id), userManager.getUserById(user2Id));
    }

    public void block() {
    JSONArray blockedList = JsonFileManager.readJsonFile(blockedFilePath);

    // Check if the relationship already exists in the blocked file
    for (int i = 0; i < blockedList.length(); i++) {
        JSONObject existingBlock = blockedList.getJSONObject(i);
        int existingUser1Id = existingBlock.getInt("user1Id");
        int existingUser2Id = existingBlock.getInt("user2Id");

        if ((existingUser1Id == relationship.getUser1().getUserId() && existingUser2Id == relationship.getUser2().getUserId()) ||
            (existingUser1Id == relationship.getUser2().getUserId() && existingUser2Id == relationship.getUser1().getUserId())) {
            System.out.println("This user is already blocked.");
            return; // Exit the method to avoid duplicate entries
        }
    }

    // If not already blocked, proceed with blocking
    JSONObject block = relationship.toJson();
    JsonFileManager.addJsonEntry(blockedFilePath, block);

    RemoveFromFriends removeFriend = new RemoveFromFriends(userManager);
    removeFriend.remove(relationship.getUser1().getUserId(), relationship.getUser2().getUserId());

    DeclineRequest decline = new DeclineRequest(userManager, relationship.getUser1().getUserId(), relationship.getUser2().getUserId());
    decline.declineRequest();
    DeclineRequest declinetheOpposite = new DeclineRequest(userManager, relationship.getUser2().getUserId(), relationship.getUser1().getUserId());
    declinetheOpposite.declineRequest();
    System.out.println("User " + relationship.getUser2().getUsername() + " blocked by " + relationship.getUser1().getUsername());
}

}
