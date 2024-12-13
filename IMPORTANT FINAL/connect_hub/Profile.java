/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect_hub;


public class Profile{

private String profilePhoto;
private String coverPhoto;
private String Bio;



 public Profile() {
        // Set default profile and cover photos and bio
        this.profilePhoto = "C:\\Users\\USER\\Documents\\GitHub\\Connect-Hub\\src\\connect_hub\\111.PNG";  // Path of default profile photo
        this.coverPhoto = "C:\\Users\\USER\\Documents\\GitHub\\Connect-Hub\\src\\connect_hub\\blankcover.jpeg";      // Path of default cover photo
        this.Bio = "This is a default bio.";            // Default bio 
    }
 public Profile(String profilePhoto, String coverPhoto, String Bio) {
        this.profilePhoto = profilePhoto;
        this.coverPhoto = coverPhoto;
        this.Bio = Bio;
        
    }
//setters and getters
    
    public String getProfilePhoto() {
        return profilePhoto;
    }

    public void setProfilePhoto(String profilePhoto) {
        this.profilePhoto = profilePhoto;
    }

    public String getCoverPhoto() {
        return coverPhoto;
    }

    public void setCoverPhoto(String coverPhoto) {
        this.coverPhoto = coverPhoto;
    }

    public String getBio() {
        return Bio;
    }

    public void setBio(String Bio) {
        this.Bio = Bio;
    }

   // @Override
   /// public void updateProfileP(String newProfileP) {
   //this.profilePhoto=newProfileP;
   // }

  //  @Override
  //  public void updateCoverP(String newCoverP) {
  // this.coverPhoto=newCoverP;
   // }
  //  @Override
  //  public void updateBio(String newbio) {
  //  this.Bio=newbio;
  //  }



}
