/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

import java.time.LocalDate;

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

    //constructor
    public Content(String contentId,String authorId,String content,LocalDate timeStamp) {
        setContentId(contentId);
        setAuthorId(authorId);
        setContent(content);
        setTimeStamp(timeStamp);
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
}
