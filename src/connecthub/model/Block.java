package connecthub.model;

/** One user blocking another. Blocks hide users from each other everywhere. */
public class Block extends UserPair {

    private Block() {
    }

    public Block(long blockerId, long blockedId) {
        super(blockerId, blockedId);
    }

    public long getBlockerId() {
        return first();
    }

    public long getBlockedId() {
        return second();
    }
}
