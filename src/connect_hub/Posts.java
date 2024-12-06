/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import org.json.JSONObject;
import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 *
 * @author USER
 */
public class Posts {
  
    private Content content;
    
   

    //constructor
    public Posts(Content content) {
        setContent(content);
       
       // p=new ArrayList<>();
       // p.add(this);
    }
public Posts()
{
    
}
    //setters
    public void setContent(Content content) {
        this.content = content;
    }

    public Content getContent() {
        return content;
    }


}
         
