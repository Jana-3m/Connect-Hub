package connecthub.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * A message for one recipient. Instances are created by
 * {@code connecthub.service.NotificationFactory}.
 */
public class Notification extends Entity {

    private long recipientId;
    private long actorId;
    private NotificationType type;
    private String message;
    private Long groupId;
    private boolean read;
    private LocalDateTime createdAt;

    private Notification() {
        // for JSON
    }

    public Notification(long recipientId, long actorId, NotificationType type, String message, Long groupId) {
        this.recipientId = recipientId;
        this.actorId = actorId;
        this.type = Objects.requireNonNull(type);
        this.message = Objects.requireNonNull(message);
        this.groupId = groupId;
        this.createdAt = LocalDateTime.now();
    }

    public long getRecipientId() {
        return recipientId;
    }

    /** The user who caused the notification. */
    public long getActorId() {
        return actorId;
    }

    public NotificationType getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public Long getGroupId() {
        return groupId;
    }

    public boolean isRead() {
        return read;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void markRead() {
        this.read = true;
    }
}
