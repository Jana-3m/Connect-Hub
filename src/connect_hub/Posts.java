/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import org.json.JSONObject;
import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 *
 * @author USER
 */
public class Posts {
  
    private Content content;
    
   

    //constructor
    public Posts(Content content) {
        setContent(content);
       
       // p=new ArrayList<>();
       // p.add(this);
    }
public Posts()
{
    
}
    //setters
    public void setContent(Content content) {
        this.content = content;
    }

    
    //database handling added
     //public JSONObject toJson() {
        //JSONObject json = new JSONObject();
        //json.put("type", "post"); 
        //json.put("content", content.toJson());
        //json.put("likes", likes);
        //json.put("Comments",comments);
      //  return json;
    //}
    //public void saveToFile() {
    //St/ring fileName = "posts.json";

    //try {
        //FileWriter writer = new FileWriter(fileName);
        //writer.write(toJson().toString(6));
      //  writer.close();
    //} catch (IOException e) {
    //    System.out.println("Error saving post to file: " + e.getMessage());
  //  }
//}

    public Content getContent() {
        return content;
    }


}
         
         /*String jsonfile= g.toJson(p);
         try (BufferedWriter w = new BufferedWriter (new FileWriter (fileName)))
         {
             w.write(jsonfile);
         }
         catch(IOException e){}*/
         
    
    /*try{
            Gson g= new Gson();
         String jsonfile= g.toJson(p);
         FileWriter writer= new FileWriter(fileName);
         writer.write(jsonfile);
         writer.close();}
         catch(IOException e){}*/
