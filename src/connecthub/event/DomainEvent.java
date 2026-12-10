package connecthub.event;

import connecthub.model.GroupRole;

/**
 * Things that happened in the app that other parts may want to react to
 * (notifications, cleanup). Publishers do not know who listens.
 */
public sealed interface DomainEvent {

    record FriendRequestSent(long senderId, long receiverId) implements DomainEvent { }

    record FriendRequestAccepted(long accepterId, long senderId) implements DomainEvent { }

    record JoinRequested(long groupId, long userId) implements DomainEvent { }

    record MemberJoined(long groupId, long userId, long approvedBy) implements DomainEvent { }

    record RoleChanged(long groupId, long userId, GroupRole newRole, long changedBy) implements DomainEvent { }

    record GroupPostCreated(long groupId, long postId, long authorId) implements DomainEvent { }

    record CommentAdded(long postId, long commentId, long authorId, long postAuthorId, Long groupId) implements DomainEvent { }

    record GroupDeleted(long groupId) implements DomainEvent { }
}
