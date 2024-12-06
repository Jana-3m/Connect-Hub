/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.awt.List;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author HP
 */
public class PostManager {

    private static ArrayList<Posts> allposts;
    Posts post;


    public PostManager() {
        this.allposts = new ArrayList<>();
    }

    public ArrayList<Posts> getPostOfUser(int userID) {
        ArrayList<Posts> userP = new ArrayList<>(); // list of user posts
        for (int i = 0; i < allposts.size(); i++) {
            post = allposts.get(i); //get the post from the list
            //System.out.println("el user id el ar3a :"+userID);
            String id=String.valueOf(userID);
          // System.out.println("el author id ya jana "+post.getContent().getAuthorId());
          // System.out.println("el user id :"+id);
            if (post.getContent().getAuthorId().equals(id)) // checks if the userId matches with author id
            {
                System.out.println("true");
                userP.add(post);
            }

        }
        return userP; // return list of posts for the given userId
    }

    public void displayPosts(int userID) {
        ArrayList<Posts> userP = getPostOfUser(userID);
        for (int i = 0; i < userP.size(); i++) {
            post = userP.get(i);
            System.out.println("Post ID: " + post.getContent().getContentId());
            System.out.println("Content: " + post.getContent().getContent());
            System.out.println("Timestamp: " + post.getContent().dateToStringFormat(LocalDate.MAX));
            System.out.println("Image URL: " + post.getContent().getImage());

            System.out.println("-----------------------------------");

        }
    }
//database handling added

public void saveToFile(ArrayList<Posts> allposts) {
    String fileName = "posts.json";
    JSONArray postArray = new JSONArray();
    
    for (Posts post : allposts) {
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
}

    public static ArrayList<Posts> readPosts() {

        try {
            String json = new String(Files.readAllBytes(Paths.get("posts.json")));
            JSONArray postArray = new JSONArray(json);
            DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE;
            for (int i = 0; i < postArray.length(); i++) {
                JSONObject Json = postArray.getJSONObject(i);
                String content = Json.getString("content");
                String authourId = Json.getString("authorId");
                String contentId = Json.getString("contentId");
                String image;
                try{
                    image = Json.getString("image");
                }
                catch (JSONException j){
                image="";}
                LocalDate doe = LocalDate.parse(Json.getString("date"), formatter);
                Content c = new Content(contentId, authourId, content, doe, image);
                allposts.add(new Posts(c));

            }

        } catch (IOException ex) {
            Logger.getLogger(PostManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return allposts;
    }
}
