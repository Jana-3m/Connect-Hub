/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import org.json.JSONObject;
import java.io.*;
import java.util.*;

/**
 *
 * @author USER
 */
public class Posts {
    private static ArrayList<Posts> p;
    private Content content;
    private int likes;
    private ArrayList<Comments> comments;

    //constructor
    public Posts(Content content, ArrayList<Comments> comments, int likes) {
        setContent(content);
        this.comments = new ArrayList<>();
        setComments(comments);
        setLikes(likes);
        p=new ArrayList<>();
        p.add(this);
    }

    //setters
    public void setContent(Content content) {
        this.content = content;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public void setComments(ArrayList<Comments> comments) {

        this.comments = comments;
    }

    //getters
    public Content getContent() {
        return content;
    }

    public ArrayList<Comments> getComments() {
        return comments;
    }

    public int getLikes() {
        return likes;
    }

    public void addComments(Comments comment) {
        comments.add(comment);
    }
    //database handling added
     public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("type", "post"); 
        json.put("content", content.toJson());
        json.put("likes", likes);
        json.put("Comments",comments);
        return json;
    }
    public void saveToFile() {
    String fileName = "posts.json";

    try {
        FileWriter writer = new FileWriter(fileName);
        writer.write(toJson().toString(6));
        writer.close();
    } catch (IOException e) {
        System.out.println("Error saving post to file: " + e.getMessage());
    }
}}
         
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
