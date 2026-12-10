package connecthub.model;

/**
 * Profile details of a user. Shares its id with the owning {@link User}.
 */
public class Profile extends Entity {

    public static final String DEFAULT_BIO = "Hey there! I'm using Connect Hub.";

    private String photoPath;
    private String coverPath;
    private String bio = DEFAULT_BIO;

    private Profile() {
        // for JSON
    }

    public static Profile defaultFor(long userId) {
        Profile profile = new Profile();
        profile.assignId(userId);
        return profile;
    }

    public long getUserId() {
        return getId();
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public String getCoverPath() {
        return coverPath;
    }

    public String getBio() {
        return bio;
    }

    public void changePhoto(String path) {
        this.photoPath = path;
    }

    public void changeCover(String path) {
        this.coverPath = path;
    }

    public void changeBio(String bio) {
        this.bio = bio == null ? "" : bio.trim();
    }
}
