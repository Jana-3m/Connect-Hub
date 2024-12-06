/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package connect_hub;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author USER
 */
public class Connect_Hub {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      ArrayList<Posts> posts = new ArrayList<>();
       PostManager postManager=new PostManager(posts);
        Content content1 = new Content("1", "user1", "This is post 1", LocalDate.now(), "D:\\New folder (2)\\Connect-Hub\\src\\connect_hub\\blankcover.JPEG");
        Content content2 = new Content("2", "user2", "This is post 2", LocalDate.now(), "D:\\New folder (2)\\Connect-Hub\\src\\connect_hub\\blankcover.JPEG");

        posts.add(new Posts(content1));
        posts.add(new Posts(content2));

       postManager.saveToFile(posts);

        
        ArrayList<Posts> loadedPosts = postManager.readPosts();
        for (Posts post : loadedPosts) {
            System.out.println(post.getContent().getContent()); 
        }
    }
    }
    

