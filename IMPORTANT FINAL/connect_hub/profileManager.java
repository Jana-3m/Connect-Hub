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
 * @author HP
 */
public class profileManager implements photoUpdate,BioUpdate {
     private static ArrayList<Profile> allprofiles=new ArrayList<>();
    Profile profile;
    int userID;
    
    public profileManager(ArrayList<Profile> allprofiles)
    { 
        
    this.allprofiles=allprofiles;
    }
    
    
    
    
        public void updateProfileP(Profile profile,String newProfileP,int userID)
    { 
        allprofiles.get(userID-1).setProfilePhoto(newProfileP); // set to new profilep
     saveToFile(allprofiles)  ; 
    
    }
    
  public void updateCoverP(Profile profile,String newCoverP,int userID){
   allprofiles.get(userID-1).setCoverPhoto(newCoverP);// set to new coverp
   saveToFile(allprofiles)  ; 
  }  
  
  
  
  public void updateBio(Profile profile, String newbio,int userID) {
    allprofiles.get(userID-1).setBio(newbio);
     saveToFile(allprofiles)  ; 
    }
    public void saveToFile(ArrayList<Profile> allprofiles) {
    String fileName = "profiles.json";
    JSONArray profileArray = new JSONArray();
    
    for (Profile profile : allprofiles) {
        JSONObject j = new JSONObject();
   j.put("profilePhoto",profile.getProfilePhoto());
   j.put("coverPhoto",profile.getCoverPhoto());
   j.put("Bio",profile.getBio());  
    //j.put("password",profile.getPassword());   
        profileArray.put(j);  
    }
    
    try {
        FileWriter writer = new FileWriter(fileName);
        writer.write(profileArray.toString(3)); 
        writer.close();
    } catch (IOException e) {
        System.out.println("Error saving post to file: " + e.getMessage());
    }
}

    public static ArrayList<Profile> readProfile() {

        try {
            String json = new String(Files.readAllBytes(Paths.get("profiles.json")));
            JSONArray profileArray = new JSONArray(json);
           
            for (int i = 0; i < profileArray.length(); i++) {
                JSONObject Json = profileArray.getJSONObject(i);
                String profilePhoto = Json.getString("profilePhoto");
                String coverPhoto = Json.getString("coverPhoto");
                String Bio = Json.getString("Bio");
               // String password = Json.getString("password");
              //  Profile profile = new Profile(profilePhoto, coverPhoto, Bio);
                allprofiles.add(new Profile(profilePhoto, coverPhoto, Bio)); // Add the profile to the list

            }

        } catch (IOException ex) {
            Logger.getLogger(PostManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return allprofiles;
    }
    

    
    
}
