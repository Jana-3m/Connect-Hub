/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author HP
 */
public class Group {
    
 private String name;
 private String description;
 private String groupPhoto;
 
 public Group(String name,String description,String photo)
 {
   setName(name);
   setDescription(description);
   setGroupPhoto(photo);
 }
 
 public Group()
 {
    //default const required by jackson 
 }
 
 
 public void setName(String name)
 {
     this.name=name;
 }
 
 public String getName()
 {
     return name;
 }
 
 public void setDescription(String d)
 {
    description=d;
 }
 
public String getDescription()
{
    return description;
}
 
public void setGroupPhoto(String photo) 
{       
    groupPhoto=photo;
}

public String getGroupPhoto()
{
    return groupPhoto;
}
    
}
