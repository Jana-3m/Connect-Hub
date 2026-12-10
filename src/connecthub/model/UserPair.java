package connecthub.model;

import java.time.LocalDateTime;

/**
 * A directed relation between two users (first -> second), e.g. a friend
 * request (sender -> receiver) or a block (blocker -> blocked).
 */
public abstract class UserPair extends Entity {

    private long firstUserId;
    private long secondUserId;
    private LocalDateTime createdAt;

    protected UserPair() {
        // for JSON
    }

    protected UserPair(long firstUserId, long secondUserId) {
        if (firstUserId == secondUserId) {
            throw new IllegalArgumentException("A user cannot relate to themselves");
        }
        this.firstUserId = firstUserId;
        this.secondUserId = secondUserId;
        this.createdAt = LocalDateTime.now();
    }

    protected long first() {
        return firstUserId;
    }

    protected long second() {
        return secondUserId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean involves(long userId) {
        return firstUserId == userId || secondUserId == userId;
    }

    public boolean connects(long a, long b) {
        return (firstUserId == a && secondUserId == b) || (firstUserId == b && secondUserId == a);
    }

    public boolean isFrom(long a, long b) {
        return firstUserId == a && secondUserId == b;
    }

    public long otherThan(long userId) {
        if (firstUserId == userId) return secondUserId;
        if (secondUserId == userId) return firstUserId;
        throw new IllegalArgumentException("User " + userId + " is not part of this relation");
    }
}
