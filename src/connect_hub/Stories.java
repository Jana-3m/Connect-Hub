/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.io.FileWriter;
import java.io.IOException;
import java.time.*;
import java.time.temporal.ChronoUnit;
import org.json.JSONObject;

/**
 *
 * @author USER
 */
public class Stories {

    private Content content;
    //constructor
    public Stories(Content content) {
        setContent(content);
    }
    //setters
    public void setContent(Content content) {
        this.content = content;
    }
    //getters
    public Content getContent() {
        return content;
    }
    //check for expired stories
    public boolean expiredStory() {
        LocalDate timeStamp = content.getTimeStamp();  
        if (timeStamp==null)
        {
            return true;
        }
        LocalDate ld=LocalDate.now();
        long hoursElapsed = ChronoUnit.HOURS.between(timeStamp.atStartOfDay(), ld.atStartOfDay());
        return hoursElapsed >= 24;

    }

  

}


   
