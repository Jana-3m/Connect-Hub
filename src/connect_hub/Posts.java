/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.util.*;

/**
 *
 * @author USER
 */
public class Posts {
    private Content content;
    private int likes;
    private ArrayList<Comments> comments;

    //constructor
    public Posts(Content content, ArrayList<Comments> comments, int likes) {
        setContent(content);
        this.comments = new ArrayList<>();
        setComments(comments);
        setLikes(likes);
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
}
