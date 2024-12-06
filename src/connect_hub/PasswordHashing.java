/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 *
 * @author HP
 */
public class PasswordHashing {
    
    
    
    
   public boolean verifyPassword(String entry,String saltSt ,String passwordStoredString)
   {
    try {
        byte[] salt=Base64.getDecoder().decode(saltSt);
            String hashedInputPassword = hashPassword(entry, salt);
            //System.out.println("entry"+hashedInputPassword);
            //System.out.println("pass"+passwordStoredString);
            return hashedInputPassword.equals(passwordStoredString);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

   }
  
    
   public String hashPassword(String password,byte []salt) {
        //byte[] salt=Base64.getDecoder().decode(saltSt);
        try {
            //System.out.println("going to hash :"+password);
            MessageDigest digest = MessageDigest.getInstance("SHA-256");    //an object that is ready to hash using the "SHA-256" algorithm
            digest.update(salt);                                             //add salt
            byte[] hashedPassword = digest.digest(password.getBytes());      //convert entered string to array of bytes, then hash it and the salt
            
            return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hashedPassword);   //convert to string
           
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }
      
 /* public  String hashPassword(String password, byte[] salt)  {
      try{
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        
        // Combine the password and salt
        messageDigest.update(salt);
        byte[] hashedPassword = messageDigest.digest(password.getBytes());
        
        // Return the hashed password encoded in Base64 for readability
       String hashedPasswordd = Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hashed);  //convert to string
 return hashedPasswordd;
      }
      catch (NoSuchAlgorithmException ex){
         ex.printStackTrace();
         return null;
     }
    }           
     */ 
  
   
  
  /*  public String hashEntry(String enteredPassword,byte[] salt)
   {
   try{
   MessageDigest digest= MessageDigest.getInstance("SHA-256");    //an object that is ready to hash using the "SHA-256" algorithm
   digest.update(salt);                                           //add salt
   byte[] hashedEntry= digest.digest(enteredPassword.getBytes());               //convert entered string to array of bytes, then hash it and the salt
   
   
   String hashedPassword = Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hashed);  //convert to string
 return hashedPassword;
        }
        catch(NoSuchAlgorithmException b)
        {
         throw new RuntimeException("Error", b);
        }
    }
    */
     
     /*  CODE CHA
     try {
            // Decode the Base64 encoded salt and stored password hash
            byte[] saltStored = Base64.getDecoder().decode(saltStoredString);  
            byte[] passwordStored = Base64.getDecoder().decode(passwordStoredString);

            // Create the MessageDigest instance for SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            
            // Update the digest with the salt
            digest.update(saltStored);  

            // Hash the entered password using the same salt
            byte[] hashedEntry = digest.digest(entry.getBytes(StandardCharsets.UTF_8));  

            // Print out the Base64 encoded hashes for debugging (remove these lines in production)
            System.out.println("Hashed Entry: " + Base64.getEncoder().encodeToString(hashedEntry));
            System.out.println("Stored Password: " + Base64.getEncoder().encodeToString(passwordStored));

            // Compare the hashes
            return MessageDigest.isEqual(hashedEntry, passwordStored);
        } catch (NoSuchAlgorithmException | IllegalArgumentException ex) {
            ex.printStackTrace();
            return false;
        } */
    
}
