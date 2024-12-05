/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;

/**
 *
 * @author USER
 */
public class Comments {
    //comment has common attributes to content (not substitutable for ther types of content; posts stories etc-LSP + SRP)
    private Content content;
    //constructor
    public Comments(Content content)
    {
        setContent(content);
    }
    //setter
    public void setContent (Content content)
    {
        this.content=content;
    }
    //getter
    public Content getContent()
    {
        return content;
    }
}
