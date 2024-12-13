/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class UserManager {
    
    ArrayList<User> users;
    public UserManager(ArrayList<User> users){
        
    this.users=users;
}
    
    
    
    public ArrayList<User> loadUsersList(){
  try{
         File file=new File("Users.json");
         
          if (!file.exists() || file.length()==0) {
                System.out.println("file is empty");
                User.setCount(0);
                return new ArrayList<>();  //return empty list if the file is empty and exit
            }
         
         ObjectMapper mapper=new ObjectMapper();
         mapper.registerModule(new JavaTimeModule());   //handle localDate
         ArrayList<User> users= mapper.readValue(file, TypeFactory.defaultInstance().constructCollectionType(ArrayList.class, User.class));
         if (!(users.isEmpty())) {
         User.setCount(users.get(users.size() - 1).getUserId());  //set count to last id in list
            }    
         return users;
        }
        catch(FileNotFoundException e)
        {
            e.printStackTrace();
            return new ArrayList<>();
        } 
        catch(IOException x)
        {
            x.printStackTrace();
            return new ArrayList<>();
        }    
}
     public void saveUsersToFile(ArrayList<User> users) {
    ObjectMapper mapper = new ObjectMapper();
    mapper.registerModule(new JavaTimeModule()); // For Java 8 Date/Time types

    File file = new File("Users.json");

    try {
        
        mapper.writeValue(file, users);   //write the updated users list to the file
       // System.out.println("Users list saved to file");

    } catch (IOException e) {
        e.printStackTrace();
        System.out.println("Error saving users to file.");
    }
   }
     
 public User getUserById(int userId) {
        
     //System.out.println(users);
     return users.get(userId-1);
           
      }    
     
    public ArrayList<User> getUsers() {
    return users;
} 
     
}
    
    
    
