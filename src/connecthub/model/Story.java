package connecthub.model;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Short-lived content that disappears 24 hours after it was shared.
 */
public class Story extends Content {

    public static final Duration LIFETIME = Duration.ofHours(24);

    private Story() {
        // for JSON
    }

    public Story(long authorId, String text, String imagePath) {
        super(authorId, text, imagePath);
    }

    public boolean isExpired(LocalDateTime now) {
        return !getCreatedAt().plus(LIFETIME).isAfter(now);
    }
}
