/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;


import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.Period;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author HP
 */
public class User {
    
     private int userId;
    private String email;
    private String username;
    private String password;
    private LocalDate dateOfBirth;
    private String status;
    private PasswordHashing v;
    

      public User(String email, String username,String password,LocalDate dateOfBirth, String status)
{
    v=new PasswordHashing();
     setUserId();
     setEmail(email);
     setUsername(username);
     setPassword(password);
     setDateOfBirth(dateOfBirth);
     setStatus(status);
}
    public User()
    {
       v=new PasswordHashing();  
    }
      public final void setUserId()
  {
    userId++;  
    System.out.println("id:"+userId);
  }
      
 public final void setEmail(String email)
  {
      if(isEmailValid(email))
      {   this.email=email;
          //System.out.println("email:"+this.email);
      }
          
  }
 
 public String getEmail()
 {
     return email;
 }
 
 public final boolean isEmailValid(String entry)
    {
    String emailRegex="^[a-zA-Z0-9_+&-]+(?:\\.[a-zA-Z0-9_+&-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$"; //email format
    Pattern pattern=Pattern.compile(emailRegex);    //create a pattern object from the regular email expression
    Matcher match=pattern.matcher(entry);          //matcher object that holds info about the string and pattern
       
    return match.matches();                         //returns true if they're matching
       
    }
 public void setUsername(String name)
  {
  this.username=name;
  // System.out.println(this.username);
  }
 
 public String getUsername()
 {
     return username;
 }

      
    public void setPassword(String password)
   {
      this.password = password;  
   }
    
   public String getPassword()
   {
       return password;
   }
    
 public void setDateOfBirth(LocalDate birthDate)
   {
      if(isAdult(birthDate))
    this.dateOfBirth=birthDate;      
   }
 
 public LocalDate getDateOfBirth()
 {
     return dateOfBirth;
 }
 
 public boolean isAdult(LocalDate birthDate)
 {
   Period age=Period.between(birthDate, LocalDate.now());
     if(age.getYears()<18)
         return false;
   else
         return true;
 }
 
 
 public void setStatus(String status)
 {
     if(status.equals("online"))
  this.status="online";   
     else if(status.equals("offline"))
   this.status="offline";
 }

public String getStatus()
{
    return status;
}



}
 
