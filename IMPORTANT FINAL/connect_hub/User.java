/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;


import java.time.LocalDate;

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
    private static int count;  //last user's id

      public User(String email, String username,String password,LocalDate dateOfBirth, String status)
{
    new PasswordHashing();
     setUserId();
     setEmail(email);
     setUsername(username);
     setPassword(password);
     setDateOfBirth(dateOfBirth);
     setStatus(status);
}
   
    public User() {
        //default constructor is required by jackson
       // setUserId();
    }    
      
      
      public final void setUserId()
  {
    userId=++count;  
    System.out.println("id:"+userId);
  }
      
      public int getUserId()
      {
          return userId;
      }
      
      public static void setCount(int c)
  {
    count=c;        
    }           
      
      
 public final void setEmail(String email)
  {
      
        this.email=email;
          //System.out.println("email:"+this.email);
      
  }
 
 public String getEmail()
 {
     return email;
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
    this.dateOfBirth=birthDate;      
   }
 
 public LocalDate getDateOfBirth()
 {
     return dateOfBirth;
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
 
