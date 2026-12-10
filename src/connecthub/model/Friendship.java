package connecthub.model;

/** An accepted, symmetric friendship. */
public class Friendship extends UserPair {

    private Friendship() {
    }

    public Friendship(long userA, long userB) {
        super(userA, userB);
    }
}
