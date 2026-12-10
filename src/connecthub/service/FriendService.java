package connecthub.service;

import connecthub.event.DomainEvent;
import connecthub.event.EventBus;
import connecthub.model.Block;
import connecthub.model.FriendRequest;
import connecthub.model.Friendship;
import connecthub.model.User;
import connecthub.persistence.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/** Friend requests, friendships, blocking and friend suggestions. */
public class FriendService {

    private final Repository<User> users;
    private final Repository<Friendship> friendships;
    private final Repository<FriendRequest> requests;
    private final Repository<Block> blocks;
    private final EventBus events;

    public FriendService(Repository<User> users, Repository<Friendship> friendships,
                         Repository<FriendRequest> requests, Repository<Block> blocks, EventBus events) {
        this.users = users;
        this.friendships = friendships;
        this.requests = requests;
        this.blocks = blocks;
        this.events = events;
    }

    // ---- queries ---------------------------------------------------------

    public Relationship relationship(long viewerId, long otherId) {
        if (viewerId == otherId) return Relationship.SELF;
        if (blocks.exists(b -> b.isFrom(viewerId, otherId))) return Relationship.BLOCKED;
        if (blocks.exists(b -> b.isFrom(otherId, viewerId))) return Relationship.BLOCKED_BY;
        if (areFriends(viewerId, otherId)) return Relationship.FRIENDS;
        if (requests.exists(r -> r.isFrom(viewerId, otherId))) return Relationship.REQUEST_SENT;
        if (requests.exists(r -> r.isFrom(otherId, viewerId))) return Relationship.REQUEST_RECEIVED;
        return Relationship.NONE;
    }

    public boolean areFriends(long a, long b) {
        return friendships.exists(f -> f.connects(a, b));
    }

    public boolean isBlockedEitherWay(long a, long b) {
        return blocks.exists(bl -> bl.connects(a, b));
    }

    public Set<Long> friendIds(long userId) {
        return friendships.findWhere(f -> f.involves(userId)).stream()
                .map(f -> f.otherThan(userId))
                .collect(Collectors.toSet());
    }

    /** Friends sorted with online users first, then by name. */
    public List<User> friendsOf(long userId) {
        Set<Long> ids = friendIds(userId);
        return users.findWhere(u -> ids.contains(u.getId())).stream()
                .sorted(Comparator.comparing(User::isOnline).reversed()
                        .thenComparing(User::getUsername, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<FriendRequest> incomingRequests(long userId) {
        return requests.findWhere(r -> r.getReceiverId() == userId).stream()
                .sorted(Comparator.comparing(FriendRequest::getCreatedAt).reversed())
                .toList();
    }

    public List<User> blockedBy(long userId) {
        Set<Long> ids = blocks.findWhere(b -> b.getBlockerId() == userId).stream()
                .map(Block::getBlockedId).collect(Collectors.toSet());
        return users.findWhere(u -> ids.contains(u.getId()));
    }

    public int mutualFriendCount(long a, long b) {
        Set<Long> mine = friendIds(a);
        return (int) friendIds(b).stream().filter(mine::contains).count();
    }

    /**
     * People you may know: users you have no relation with, ranked by the
     * number of mutual friends.
     */
    public List<User> suggestions(long userId, int limit) {
        Set<Long> mine = friendIds(userId);
        return users.findWhere(u -> relationship(userId, u.getId()) == Relationship.NONE).stream()
                .sorted(Comparator.comparingLong((User u) -> friendIds(u.getId()).stream().filter(mine::contains).count())
                        .reversed()
                        .thenComparing(User::getUsername, String.CASE_INSENSITIVE_ORDER))
                .limit(limit)
                .toList();
    }

    // ---- commands --------------------------------------------------------

    public void sendRequest(long senderId, long receiverId) {
        requireUser(receiverId);
        switch (relationship(senderId, receiverId)) {
            case SELF -> throw new ServiceException("You can't add yourself.");
            case FRIENDS -> throw new ServiceException("You are already friends.");
            case REQUEST_SENT -> throw new ServiceException("Friend request already sent.");
            case REQUEST_RECEIVED -> throw new ServiceException("This user already sent you a request. Accept it instead.");
            case BLOCKED, BLOCKED_BY -> throw new ServiceException("You can't send a request to this user.");
            case NONE -> {
                requests.save(new FriendRequest(senderId, receiverId));
                events.publish(new DomainEvent.FriendRequestSent(senderId, receiverId));
            }
        }
    }

    public void acceptRequest(long receiverId, long senderId) {
        int removed = requests.deleteWhere(r -> r.isFrom(senderId, receiverId));
        Validation.require(removed > 0, "This friend request no longer exists.");
        friendships.save(new Friendship(senderId, receiverId));
        events.publish(new DomainEvent.FriendRequestAccepted(receiverId, senderId));
    }

    public void declineRequest(long receiverId, long senderId) {
        requests.deleteWhere(r -> r.isFrom(senderId, receiverId));
    }

    public void cancelRequest(long senderId, long receiverId) {
        requests.deleteWhere(r -> r.isFrom(senderId, receiverId));
    }

    public void removeFriend(long userId, long friendId) {
        int removed = friendships.deleteWhere(f -> f.connects(userId, friendId));
        Validation.require(removed > 0, "You are not friends with this user.");
    }

    /** Blocking also ends any friendship and pending requests between the two users. */
    public void block(long blockerId, long blockedId) {
        Validation.require(blockerId != blockedId, "You can't block yourself.");
        requireUser(blockedId);
        if (blocks.exists(b -> b.isFrom(blockerId, blockedId))) return;
        friendships.deleteWhere(f -> f.connects(blockerId, blockedId));
        requests.deleteWhere(r -> r.connects(blockerId, blockedId));
        blocks.save(new Block(blockerId, blockedId));
    }

    public void unblock(long blockerId, long blockedId) {
        blocks.deleteWhere(b -> b.isFrom(blockerId, blockedId));
    }

    private void requireUser(long userId) {
        Validation.require(users.findById(userId).isPresent(), "User not found.");
    }
}
