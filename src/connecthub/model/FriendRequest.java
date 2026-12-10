package connecthub.model;

/** A pending friend request. Accepting turns it into a {@link Friendship}. */
public class FriendRequest extends UserPair {

    private FriendRequest() {
    }

    public FriendRequest(long senderId, long receiverId) {
        super(senderId, receiverId);
    }

    public long getSenderId() {
        return first();
    }

    public long getReceiverId() {
        return second();
    }
}
