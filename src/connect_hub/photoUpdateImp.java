/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import com.google.gson.Gson;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author HP
 */
public class photoUpdateImp implements photoUpdate {
    
    public void updateProfileP(Profile profile,String newProfileP)
    { profile.setProfilePhoto(newProfileP); // set to new profilep
     saveToFile(profile)  ; 
    
    }
    
  public void updateCoverP(Profile profile,String newCoverP){
   profile.setCoverPhoto(newCoverP);// set to new coverp
   saveToFile(profile)  ; 
  }   
    public void saveToFile(Profile profile) {// save update to file
     try {
     Gson gson = new Gson();
     String jsonProfile = gson.toJson(profile);
      FileWriter writer = new FileWriter("profile.json");
     writer.write(jsonProfile);
     writer.close();
 System.out.println("Profile saved to file: " +"profile.json");
        } catch (IOException e) {
            System.out.println("Error saving profile to file: ");
        }
    }

        

}

