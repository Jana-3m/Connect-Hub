/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author Kimo Store
 */
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

import org.json.JSONArray;
import org.json.JSONObject;

public class FriendSuggestions{


    private FriendRelationship relationship;
    private String usersFilePath = "users.json";;
    private String friendsFilePath = "friendships.json";
    private String blockedFilePath = "blocked.json";
    public FriendSuggestions(FriendRelationship relationship) {
        this.relationship = relationship;
    }

    public ArrayList<String> suggestFriends() {
        
        ArrayList<String> suggestions = new ArrayList<>();
        try{
        
        JSONArray users = FileManager.readJsonFile(usersFilePath);
        JSONArray friends = FileManager.readJsonFile(friendsFilePath);
        JSONArray blocked = FileManager.readJsonFile(blockedFilePath);

        for (int i = 0; i < users.length(); i++) {
            String potentialFriendId = users.getJSONObject(i).getString("userId");

            if (potentialFriendId.equals(relationship.getUser1Id())) {
                continue;
            }

            boolean isFriend = false;
            for (int j = 0; j < friends.length(); j++) {
                JSONObject friend = friends.getJSONObject(j);
                if ((friend.getString("User1Id").equals(relationship.getUser1Id()) && friend.getString("User2Id").equals(potentialFriendId)) ||
                    (friend.getString("User2Id").equals(relationship.getUser1Id()) && friend.getString("User1Id").equals(potentialFriendId))) {
                    isFriend = true;
                    break;
                }
            }
            if (isFriend) {
                continue;
            }

            boolean isBlocked = false;
            for (int k = 0; k < blocked.length(); k++) {
                JSONObject block = blocked.getJSONObject(k);
                if ((block.getString("User1Id").equals(relationship.getUser1Id()) && block.getString("User2Id").equals(potentialFriendId)) ||
                    (block.getString("User2Id").equals(relationship.getUser1Id()) && block.getString("User1Id").equals(potentialFriendId))) {
                    isBlocked = true;
                    break;
                }
            }
            if (isBlocked) {
                continue;
            }

            suggestions.add(potentialFriendId);
        }

        return suggestions;
        }catch(Exception e){
            e.printStackTrace();
        }
        return suggestions;
    }
    
}
