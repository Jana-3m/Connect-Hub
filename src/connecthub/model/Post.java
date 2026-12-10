package connecthub.model;

/**
 * A post on a user's timeline, or inside a group when {@code groupId} is set.
 */
public class Post extends Content {

    private Long groupId;

    private Post() {
        // for JSON
    }

    private Post(long authorId, String text, String imagePath, Long groupId) {
        super(authorId, text, imagePath);
        this.groupId = groupId;
    }

    public static Post personal(long authorId, String text, String imagePath) {
        return new Post(authorId, text, imagePath, null);
    }

    public static Post inGroup(long authorId, long groupId, String text, String imagePath) {
        return new Post(authorId, text, imagePath, groupId);
    }

    public Long getGroupId() {
        return groupId;
    }

    public boolean isGroupPost() {
        return groupId != null;
    }

    public boolean belongsTo(long groupId) {
        return this.groupId != null && this.groupId == groupId;
    }
}
