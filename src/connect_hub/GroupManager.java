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
public class GroupManager {
    
    public ArrayList<Group> loadGroupsList()
    {
       try{
         File file=new File("Groups.json");
         
          if (!file.exists() || file.length()==0) {
                System.out.println("file is empty");
                //User.setCount(0);
                return new ArrayList<>();  //return empty list if the file is empty and exit
            }
         
         ObjectMapper mapper=new ObjectMapper();
         ArrayList<Group> groups= mapper.readValue(file, TypeFactory.defaultInstance().constructCollectionType(ArrayList.class, Group.class));
         return groups;
        /* if (!(groups.isEmpty())) {
         User.setCount(users.get(users.size() - 1).getUserId());  //set count to last id in list
            }    
         return users;
*/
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
    }
    
    

