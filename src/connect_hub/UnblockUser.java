/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author Kimo Store
 */

import java.time.LocalDate;
import org.json.JSONArray;
import org.json.JSONObject;

public class UnblockUser{
    private FriendRelationship relationship;
    private String blockedFilePath = "blocked.json";
    public UnblockUser(String user1Id, String user2Id) {
        this.relationship = new FriendRelationship(user1Id, user2Id);
    }
    public void unblock() {
        JSONArray blockedList = FileManager.readJsonFile(blockedFilePath);
        for (int i = 0; i < blockedList.length(); i++) {
            JSONObject blocked = blockedList.getJSONObject(i);
            if (blocked.getString("User1Id").equals(relationship.getUser1Id()) &&
                blocked.getString("User2Id").equals(relationship.getUser2Id())) {
                blockedList.remove(i);
                FileManager.writeJsonFile(blockedFilePath, blockedList);
                System.out.println("User " + relationship.getUser2Id() + " unblocked by " + relationship.getUser1Id());
                return;
            }
        }
        System.out.println("No blocked user found to unblock.");
    }

   
}


