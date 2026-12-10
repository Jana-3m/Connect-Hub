package connecthub.model;

/** A comment on a post. Shares author, text and timestamp handling with other content. */
public class Comment extends Content {

    private long postId;

    private Comment() {
        // for JSON
    }

    public Comment(long postId, long authorId, String text) {
        super(authorId, text, null);
        this.postId = postId;
    }

    public long getPostId() {
        return postId;
    }

    public boolean isOn(long postId) {
        return this.postId == postId;
    }
}
