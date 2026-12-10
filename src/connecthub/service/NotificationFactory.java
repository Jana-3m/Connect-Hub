package connecthub.service;

import connecthub.event.DomainEvent;
import connecthub.event.DomainEvent.CommentAdded;
import connecthub.event.DomainEvent.FriendRequestAccepted;
import connecthub.event.DomainEvent.FriendRequestSent;
import connecthub.event.DomainEvent.GroupPostCreated;
import connecthub.event.DomainEvent.JoinRequested;
import connecthub.event.DomainEvent.MemberJoined;
import connecthub.event.DomainEvent.RoleChanged;
import connecthub.model.Group;
import connecthub.model.GroupRole;
import connecthub.model.Membership;
import connecthub.model.Notification;
import connecthub.model.NotificationType;
import connecthub.model.User;
import connecthub.persistence.Repository;

import java.util.List;

/**
 * Factory that turns a {@link DomainEvent} into the notifications it should
 * produce: who receives them, which type, and the message text.
 */
public class NotificationFactory {

    private final Repository<User> users;
    private final Repository<Group> groups;

    public NotificationFactory(Repository<User> users, Repository<Group> groups) {
        this.users = users;
        this.groups = groups;
    }

    public List<Notification> create(DomainEvent event) {
        if (event instanceof FriendRequestSent e) {
            return List.of(new Notification(e.receiverId(), e.senderId(), NotificationType.FRIEND_REQUEST,
                    name(e.senderId()) + " sent you a friend request.", null));
        }
        if (event instanceof FriendRequestAccepted e) {
            return List.of(new Notification(e.senderId(), e.accepterId(), NotificationType.FRIEND_ACCEPTED,
                    name(e.accepterId()) + " accepted your friend request.", null));
        }
        if (event instanceof JoinRequested e) {
            return groups.findById(e.groupId()).map(g -> g.getMembers().stream()
                    .filter(m -> m.getRole().canManageMembers())
                    .map(m -> new Notification(m.getUserId(), e.userId(), NotificationType.JOIN_REQUEST,
                            name(e.userId()) + " asked to join " + g.getName() + ".", g.getId()))
                    .toList()).orElse(List.of());
        }
        if (event instanceof MemberJoined e) {
            return groups.findById(e.groupId()).map(g -> List.of(
                    new Notification(e.userId(), e.approvedBy(), NotificationType.GROUP_JOINED,
                            "You were added to " + g.getName() + ".", g.getId()))).orElse(List.of());
        }
        if (event instanceof RoleChanged e) {
            return groups.findById(e.groupId()).map(g -> List.of(
                    new Notification(e.userId(), e.changedBy(), NotificationType.GROUP_ROLE_CHANGED,
                            roleMessage(e.newRole(), g), g.getId()))).orElse(List.of());
        }
        if (event instanceof GroupPostCreated e) {
            return groups.findById(e.groupId()).map(g -> g.getMembers().stream()
                    .map(Membership::getUserId)
                    .filter(id -> id != e.authorId())
                    .map(id -> new Notification(id, e.authorId(), NotificationType.GROUP_POST,
                            name(e.authorId()) + " posted in " + g.getName() + ".", g.getId()))
                    .toList()).orElse(List.of());
        }
        if (event instanceof CommentAdded e && e.authorId() != e.postAuthorId()) {
            return List.of(new Notification(e.postAuthorId(), e.authorId(), NotificationType.COMMENT,
                    name(e.authorId()) + " commented on your post.", e.groupId()));
        }
        return List.of();
    }

    private String roleMessage(GroupRole role, Group g) {
        return switch (role) {
            case PRIMARY_ADMIN -> "You are now the primary admin of " + g.getName() + ".";
            case ADMIN -> "You were promoted to admin in " + g.getName() + ".";
            case MEMBER -> "You are now a member (no longer admin) in " + g.getName() + ".";
        };
    }

    private String name(long userId) {
        return users.findById(userId).map(User::getUsername).orElse("Someone");
    }
}
