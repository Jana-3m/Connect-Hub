/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class GroupsManager {
    private ArrayList<Groups> groups;
    private UserManager userManager;

    public GroupsManager(UserManager userManager) {
        this.groups = new ArrayList<>();
        this.userManager = userManager;
    }

    public void createGroup(String groupName, String description, String groupPicture, int primaryAdminId, MemberManager memberManager) {
        if (getGroupByName(groupName) != null) {
            System.out.println("Error: A group with this name already exists.");
            return;
        }

        User primaryAdmin = userManager.getUserById(primaryAdminId);
        if (primaryAdmin == null) {
            System.out.println("Error: Invalid Primary Admin ID.");
            return;
        }

        // Create the new group
        Groups newGroup = new Groups(groupName, description, groupPicture);

        // Add the creator (primary admin) to the group as the first member
        Member primaryAdminMember = new Member(primaryAdmin, "Primary Admin");
        memberManager.addMemberToGroup(newGroup, primaryAdminMember);

        // Add the new group to the list
        groups.add(newGroup);
        
        // Save the group list to the file
        saveGroupsToFile();
        System.out.println("Group '" + groupName + "' created successfully with " + primaryAdmin.getUsername() + " as the Primary Admin.");
    }

    public Groups getGroupByName(String groupName) {
        for (Groups group : groups) {
            if (group.getName().equalsIgnoreCase(groupName)) {
                return group;
            }
        }
        return null;
    }

    public void saveGroupsToFile() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        File file = new File("groups.json");
        try {
            mapper.writeValue(file, groups);
            System.out.println("Groups saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error saving groups to file.");
        }
    }

    public void loadGroupsFromFile() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        File file = new File("groups.json");
        try {
            if (file.exists() && file.length() > 0) {
                groups = mapper.readValue(file, mapper.getTypeFactory().constructCollectionType(ArrayList.class, Groups.class));
                System.out.println("Groups loaded successfully.");
            } else {
                groups = new ArrayList<>();
                System.out.println("No groups found in the file.");
            }
        } catch (IOException e) {
            e.printStackTrace();
            groups = new ArrayList<>();
            System.out.println("Error loading groups from file.");
        }
    }

    public JSONArray getGroupsAsJsonArray() {
        JSONArray groupsArray = new JSONArray();
        for (Groups group : groups) {
            groupsArray.put(group.toJson());
        }
        return groupsArray;
    }
}
