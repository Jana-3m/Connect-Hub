/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class Member {
    private User user;  // The user in the group
    private String role;  // The role/status of the user in the group (Primary Admin, Admin, Member)

    // Constructor to initialize a member with a user and their role
    public Member(User user, String status) {
        this.user = user;
        this.role = status;
    }
    
    
    public Member()
    {
        
    }

    // Getter and Setter for user
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    // Getter and Setter for role (role in the group)
    public String getRole() {
        return role;
    }

    public void setRole(String status) {
        this.role = status;
    }
    public JSONObject toJson() {
        JSONObject memberJson = new JSONObject();
        memberJson.put("userId", user.getUserId());
        memberJson.put("username", user.getUsername());
        memberJson.put("email", user.getEmail());
        memberJson.put("dateOfBirth", user.getDateOfBirth().toString());
        memberJson.put("status", user.getStatus());
        memberJson.put("role", role);
        return memberJson;
    }
}
