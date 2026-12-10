package connecthub.model;

import java.time.LocalDateTime;
import java.util.Objects;

/** A user's membership in a group. Stores the user id only, never a copy of the user. */
public class Membership {

    private long userId;
    private GroupRole role;
    private LocalDateTime joinedAt;

    private Membership() {
        // for JSON
    }

    public Membership(long userId, GroupRole role) {
        this.userId = userId;
        this.role = Objects.requireNonNull(role);
        this.joinedAt = LocalDateTime.now();
    }

    public long getUserId() {
        return userId;
    }

    public GroupRole getRole() {
        return role;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    void changeRole(GroupRole role) {
        this.role = Objects.requireNonNull(role);
    }
}
