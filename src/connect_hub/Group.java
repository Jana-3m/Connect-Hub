/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Kimo Store
 */
public class Group {
    private String name;
    private String description; //profile details directly in Group class
    private String groupPicture; //path to the group picture
    private ArrayList<Member> members;
    private int groupId;
    private static int count;
    private ArrayList<Post> posts;
    

    public Group(String name, String description, String groupPicture) {
        this.name = name;
        this.description = description;
        setGroupPicture(groupPicture);
        this.members = new ArrayList<>();
        setGroupId();
        System.out.println("id "+groupId);
        posts=new ArrayList<>();
    }

    public Group()
    {
        
    }
    
    public void setGroupId()
    {
      groupId=++count;  
    
    }
    
    
   public static void setCount(int c)
  {
    count=c;        
  }           
  
   @JsonIgnore
   public int getCount()
   {
       return count;
   }
    
    public int getGroupId()
    {
        return groupId;
    }
    
    public String getName() {
        return name;
    }

    public void setGroupPicture(String pic)
    {
        this.groupPicture=pic;
    }
    
    
    public String getDescription() {
          return description;
    }


    public String getGroupPicture() {
        return groupPicture;
    }

    public void addMember(Member member)
    {
      members.add(member);
    }
    
    public ArrayList<Post> getPosts()
    {
        return posts;
    }
    
    public void setPosts(ArrayList<Post> posts)
    {
     this.posts=posts;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    // Convert Group to JSON object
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
