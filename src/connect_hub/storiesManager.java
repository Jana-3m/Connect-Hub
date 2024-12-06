/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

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
import org.json.JSONObject;

/**
 *
 * @author USER
 */
public class storiesManager {
  private static ArrayList<Stories> allstories;
  Stories story;
    
 public storiesManager(ArrayList<Stories> allstories) {
 this.allstories=allstories;   
}  
 public void saveToFile(ArrayList<Stories> allstories) {
    String fileName = "stories.json";
    JSONArray sArray = new JSONArray();
    
    for (Stories stories : allstories) {
        JSONObject j = new JSONObject();
      
        Content content = stories.getContent();
        
        j.put("content", content.getContent());
        j.put("authorId", content.getAuthorId());
        j.put("contentId", content.getContentId());
        j.put("image", content.getImage());
        j.put("date", content.getTimeStamp().toString());
        
        sArray.put(j);  
    }
    
    try {
        FileWriter writer = new FileWriter(fileName);
        writer.write(sArray.toString(6)); 
        writer.close();
    } catch (IOException e) {
        System.out.println("Error saving post to file: " + e.getMessage());
    }
}

    public static ArrayList<Stories> readStories() {

        try {
            String json = new String(Files.readAllBytes(Paths.get("stories.json")));
            JSONArray sArray = new JSONArray(json);
            DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE;
            for (int i = 0; i < sArray.length(); i++) {
                JSONObject Json = sArray.getJSONObject(i);
                String content = Json.getString("content");
                String authourId = Json.getString("authorId");
                String contentId = Json.getString("contentId");
                String image = Json.getString("image");
                LocalDate doe = LocalDate.parse(Json.getString("date"), formatter);
                Content c = new Content(contentId, authourId, content, doe, image);
                allstories.add(new Stories(c));

            }

        } catch (IOException ex) {
            Logger.getLogger(PostManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return allstories;
    }     
    
}
