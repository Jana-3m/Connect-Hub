/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package connect_hub;

import frontend.UserMainFrame;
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
<<<<<<< Updated upstream
=======
      ArrayList<Posts> posts = new ArrayList<>();
       PostManager postManager=new PostManager(posts);
        Content content1 = new Content("1", "user1", "This is post 1", LocalDate.now(), "D:\\New folder (2)\\Connect-Hub\\src\\connect_hub\\blankcover.JPEG");
        Content c=new Content("1", "user1", "pppppppppp", LocalDate.now(), "D:\\New folder (2)\\Connect-Hub\\src\\connect_hub\\blankcover.JPEG");
        Content content2 = new Content("2", "user2", "This is post 2", LocalDate.now(), "D:\\New folder (2)\\Connect-Hub\\src\\connect_hub\\blankcover.JPEG");
>>>>>>> Stashed changes

        // TODO code application logic here
       // LocalDate parsed = LocalDate.parse("2004-12-02");
        //User u=new User("jana@gmail.co","jh","190a",parsed,"ol");
        //System.out.println("status: "+u.getStatus());
       UserMainFrame ur=new UserMainFrame();
    ArrayList<Posts> posts = new ArrayList<>();
    PostManager postManager=new PostManager(posts);
    Content content1 = new Content("1", "1", "This is post 1", LocalDate.now(), "C:\\Users\\HP\\Documents\\Programming 2\\Connect-Hub\\src\\connect_hub\\blankcover.jpeg");
       
        Content c = new Content("1", "1", "recent add post", LocalDate.now(), "C:\\Users\\HP\\Documents\\Programming 2\\Connect-Hub\\src\\connect_hub\\blankcover.jpeg");
        Content content2 = new Content("2", "2", "This is post 2", LocalDate.now(), "C:\\Users\\HP\\Documents\\Programming 2\\Connect-Hub\\src\\connect_hub\\blankcover.jpeg");
        posts.add(new Posts(c));
        posts.add(new Posts(content1));
        posts.add(new Posts(c));
        posts.add(new Posts(content2));

       postManager.saveToFile(posts);

        
        ArrayList<Posts> loadedPosts = postManager.readPosts();
        for (Posts post : loadedPosts) {
            System.out.println(post.getContent().getContent()); 
        }
       
    } 
}   
      
        
    