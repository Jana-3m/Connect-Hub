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
public void setMembers(ArrayList<Member> members)
{
    this.members=members;
 ///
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
    
        @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Group Name: ").append(name).append("\n");
        sb.append("Description: ").append(description).append("\n");
        sb.append("Group Picture: ").append(groupPicture).append("\n");
        sb.append("Group ID: ").append(groupId).append("\n");
        
        // Printing members
        sb.append("Members:\n");
        for (Member member : members) {
            sb.append("  - ").append(member.getUser().getUsername())
              .append(" (Role: ").append(member.getRole()).append(")\n");
        }
        
        // Printing posts
        sb.append("Posts:\n");
        for (Post post : posts) {
            sb.append("  - Content: ").append(post.getContent().getContent())
              .append(" (Posted by user ID: ").append(post.getContent().getAuthorId()).append(")\n");
            sb.append("    Image: ").append(post.getContent().getImage()).append("\n");
            //sb.append("    Time: ").append(Arrays.toString(post.getContent().getTimeStamp())).append("\n");
        }

        return sb.toString();
    }
    
    
    
    
    
    
    
    
}
