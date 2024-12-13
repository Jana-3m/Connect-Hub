/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class GroupManager {
    private ArrayList<Group> groups;
    private UserManager userManager;
Group g;
    public GroupManager(UserManager userManager) {
        this.groups = new ArrayList<>();
        this.userManager = userManager;
    }

   
    
    
    public Group getGroupByName(String groupName) {
        for (Group group : groups) {
            if (group.getName().equalsIgnoreCase(groupName)) {
                return group;
            }
        }
        return null;
    }

    public void saveGroupsToFile(ArrayList<Group> groups) {
        
        System.out.println("awel group(IN SAVE)"+groups); 
      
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
            // Reading groups from the JSON file
            groups = mapper.readValue(file, mapper.getTypeFactory().constructCollectionType(ArrayList.class, Group.class));
            
            // Debugging output
            //System.out.println("Groups loaded successfully. Number of groups loaded: " + groups.size());
            
            // Only set the count if the list is not empty
            if (!groups.isEmpty()) {
                Group.setCount(groups.get(groups.size() - 1).getGroupId());  // Set count to last id in the list
            } else {
                Group.setCount(0); // If no groups are loaded, reset count to 0
            }
        } else {
            groups = new ArrayList<>();
            Group.setCount(0);
            System.out.println("No groups found in the file.");
        }
    } catch (IOException e) {
        e.printStackTrace();
        groups = new ArrayList<>();
        Group.setCount(0);
        System.out.println("Error loading groups from file.");
    }

    // Debugging output in case of no groups loaded
    if (groups.isEmpty()) {
        System.out.println("Groups list is empty after loading.");
    }
}


    public JSONArray getGroupsAsJsonArray() {
        JSONArray groupsArray = new JSONArray();
        for (Group group : groups) {
            groupsArray.put(group.toJson());
        }
        return groupsArray;
    }
    
    public ArrayList<Group> getGroupsList()
    {
        loadGroupsFromFile();
        return groups;
    }
    public ArrayList<Integer> getAllMemberIdsByGroupId(int groupId){
   ArrayList<Integer> memberIds=new ArrayList<>()  ;
        for(int i=0;i<groups.size();i++){
    g=groups.get(i);
    if (g.getGroupId()== groupId)
    {
        for(Member member: g.getMembers())
        {
            memberIds.add(member.getUser().getUserId());
        }
    }
   
    }
   
    return memberIds;
    

   /* public void savePostsToFile(ArrayList<Post> allposts) {
    String fileName = "groupPosts.json";
    JSONArray postArray = new JSONArray();
    
    for (Post post : allposts) {
        JSONObject j = new JSONObject();
      
        Content content = post.getContent();
        
        j.put("content", content.getContent());
        j.put("authorId", content.getAuthorId());
        j.put("contentId", content.getContentId());
        j.put("image", content.getImage());
        j.put("date", content.getTimeStamp().toString());
        
        postArray.put(j);  
    }
    
    try {
        FileWriter writer = new FileWriter(fileName);
        writer.write(postArray.toString(6)); 
        writer.close();
    } catch (IOException e) {
        System.out.println("Error saving post to file: " + e.getMessage());
    }
}  */
    
    
    
    
}


