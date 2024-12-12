/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;
import org.json.JSONObject;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author USER
 */
public class Content {

    //posts and content are not substitutable-stories, composition (LSP)
    private String contentId;
    private String authorId;
    private String content;
    private LocalDate timeStamp;
    private String image;

    //constructor
    public Content(String contentId,String authorId,String content,LocalDate timeStamp,String image) {
        setContentId(contentId);
        setAuthorId(authorId);
        setContent(content);
        setTimeStamp(timeStamp);
        this.image=image;
    }
    public Content()
    {
        
    }

    //setters
    public void setContentId(String contentId) {
        this.contentId = contentId;
    }

    public void setAuthorId(String authorId) {
        this.authorId = authorId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setTimeStamp(LocalDate timeStamp) {
        this.timeStamp = timeStamp;
    }

    public void setImage(String image) {
        this.image = image;
    }

    //getters
    public String getContentId() {
        return contentId;
    }

    public String getAuthorId() {
        return authorId;
    }

    public String getContent() {
        return content;
    }

    public LocalDate getTimeStamp() {
        return timeStamp;
    }

    public String getImage() {
        return image;
    }
    
    //database handling added
    public String dateToStringFormat(LocalDate timeStamp)  //resolving inaccessible object Exception
    {
        DateTimeFormatter f=DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return timeStamp.format(f);
    }
  
}
