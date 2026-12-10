package connecthub.model;

import java.time.LocalDateTime;

/** A pending request from a user to join a group. */
public class JoinRequest extends Entity {

    private long groupId;
    private long userId;
    private LocalDateTime createdAt;

    private JoinRequest() {
        // for JSON
    }

    public JoinRequest(long groupId, long userId) {
        this.groupId = groupId;
        this.userId = userId;
        this.createdAt = LocalDateTime.now();
    }

    public long getGroupId() {
        return groupId;
    }

    public long getUserId() {
        return userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
