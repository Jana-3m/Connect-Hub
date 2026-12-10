package connecthub.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Common state and behaviour of user-authored content (posts and stories).
 */
public abstract class Content extends Entity {

    private long authorId;
    private String text;
    private String imagePath;
    private LocalDateTime createdAt;

    protected Content() {
        // for JSON
    }

    protected Content(long authorId, String text, String imagePath) {
        this.authorId = authorId;
        this.text = text == null ? "" : text.trim();
        this.imagePath = blankToNull(imagePath);
        this.createdAt = LocalDateTime.now();
    }

    public long getAuthorId() {
        return authorId;
    }

    public String getText() {
        return text;
    }

    public String getImagePath() {
        return imagePath;
    }

    public boolean hasImage() {
        return imagePath != null;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isAuthoredBy(long userId) {
        return authorId == userId;
    }

    public void edit(String newText) {
        this.text = Objects.requireNonNull(newText).trim();
    }

    private static String blankToNull(String s) {
        return s == null || s.isBlank() ? null : s;
    }
}
