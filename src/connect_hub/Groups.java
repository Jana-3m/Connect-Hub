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
public class Groups {
    private String name;
    private String description; // Profile details directly in Groups class

    private String groupPicture; // Path to the group picture
    private ArrayList<Member> members;
     public Groups() {
        this.members = new ArrayList<>();
    }
    public Groups(String name, String description, String groupPicture) {
        this.name = name;
        this.description = description;
        this.groupPicture = "\"C:\\Users\\Kimo Store\\Pictures\\image1.PNG\"";
        
        this.members = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
          return description;
    }


    public String getGroupPicture() {
        return groupPicture;
    }


    public ArrayList<Member> getMembers() {
        return members;
    }

    // Convert Groups to JSON object
    public JSONObject toJson() {
        JSONObject groupJson = new JSONObject();
        groupJson.put("name", name);
        groupJson.put("description", description);
        groupJson.put("groupPicture", groupPicture);

        // Add members to JSON
        JSONArray membersArray = new JSONArray();
        for (Member member : members) {
            membersArray.put(member.toJson());
        }
        groupJson.put("members", membersArray);

        return groupJson;
    }
}
