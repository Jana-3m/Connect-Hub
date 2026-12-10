package connecthub.service;

import connecthub.event.DomainEvent;
import connecthub.event.EventBus;
import connecthub.model.Group;
import connecthub.model.GroupRole;
import connecthub.model.JoinRequest;
import connecthub.persistence.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

/** Creating groups, membership, join requests and role management. */
public class GroupService {

    private final Repository<Group> groups;
    private final Repository<JoinRequest> joinRequests;
    private final FriendService friends;
    private final EventBus events;

    public GroupService(Repository<Group> groups, Repository<JoinRequest> joinRequests,
                        FriendService friends, EventBus events) {
        this.groups = groups;
        this.joinRequests = joinRequests;
        this.friends = friends;
        this.events = events;
    }

    // ---- queries ---------------------------------------------------------

    public Group get(long groupId) {
        return groups.findById(groupId).orElseThrow(() -> new ServiceException("This group no longer exists."));
    }

    public Optional<Group> find(long groupId) {
        return groups.findById(groupId);
    }

    public Optional<GroupRole> roleOf(long groupId, long userId) {
        return find(groupId).flatMap(g -> g.roleOf(userId));
    }

    public List<Group> groupsOf(long userId) {
        return sortedByName(groups.findWhere(g -> g.isMember(userId)));
    }

    public List<Group> search(String query) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        if (q.isEmpty()) return List.of();
        return sortedByName(groups.findWhere(g -> g.getName().toLowerCase(Locale.ROOT).contains(q)));
    }

    /** Groups the user isn't in, ranked by how many of their friends are members. */
    public List<Group> suggestions(long userId, int limit) {
        Set<Long> myFriends = friends.friendIds(userId);
        return groups.findWhere(g -> !g.isMember(userId)).stream()
                .sorted(Comparator.comparingLong((Group g) -> g.getMembers().stream()
                                .filter(m -> myFriends.contains(m.getUserId())).count()).reversed()
                        .thenComparing(Comparator.comparingInt(Group::memberCount).reversed()))
                .limit(limit)
                .toList();
    }

    public boolean hasPendingRequest(long userId, long groupId) {
        return joinRequests.exists(r -> r.getUserId() == userId && r.getGroupId() == groupId);
    }

    public List<JoinRequest> pendingRequests(long actorId, long groupId) {
        requirePermission(get(groupId), actorId, GroupRole::canManageMembers, "Only admins can see join requests.");
        return joinRequests.findWhere(r -> r.getGroupId() == groupId);
    }

    // ---- commands --------------------------------------------------------

    public Group create(long creatorId, String name, String description, String photoPath) {
        String n = Validation.nonBlank(name, "Group name");
        Validation.require(n.length() >= 3 && n.length() <= 40, "Group name must be 3-40 characters.");
        Validation.require(!groups.exists(g -> g.getName().equalsIgnoreCase(n)), "A group with this name already exists.");
        return groups.save(new Group(n, description, photoPath, creatorId));
    }

    public void updateDetails(long actorId, long groupId, String description, String photoPath) {
        Group g = get(groupId);
        requirePermission(g, actorId, GroupRole::canManageMembers, "Only admins can edit the group.");
        g.updateDetails(description, photoPath);
        groups.save(g);
    }

    public void requestToJoin(long userId, long groupId) {
        Group g = get(groupId);
        Validation.require(!g.isMember(userId), "You are already a member of this group.");
        Validation.require(!hasPendingRequest(userId, groupId), "Your request is already pending.");
        joinRequests.save(new JoinRequest(groupId, userId));
        events.publish(new DomainEvent.JoinRequested(groupId, userId));
    }

    public void cancelJoinRequest(long userId, long groupId) {
        joinRequests.deleteWhere(r -> r.getUserId() == userId && r.getGroupId() == groupId);
    }

    public void approveRequest(long actorId, long requestId) {
        JoinRequest request = requireRequest(requestId);
        Group g = get(request.getGroupId());
        requirePermission(g, actorId, GroupRole::canManageMembers, "Only admins can approve requests.");
        joinRequests.delete(requestId);
        if (!g.isMember(request.getUserId())) {
            g.addMember(request.getUserId());
            groups.save(g);
            events.publish(new DomainEvent.MemberJoined(g.getId(), request.getUserId(), actorId));
        }
    }

    public void declineRequest(long actorId, long requestId) {
        JoinRequest request = requireRequest(requestId);
        requirePermission(get(request.getGroupId()), actorId, GroupRole::canManageMembers, "Only admins can decline requests.");
        joinRequests.delete(requestId);
    }

    public void removeMember(long actorId, long groupId, long userId) {
        Group g = get(groupId);
        GroupRole actorRole = requirePermission(g, actorId, GroupRole::canManageMembers, "Only admins can remove members.");
        GroupRole targetRole = g.roleOf(userId).orElseThrow(() -> new ServiceException("User is not a member."));
        Validation.require(actorRole.outranks(targetRole), "You can only remove members ranked below you.");
        g.removeMember(userId);
        groups.save(g);
    }

    public void promote(long actorId, long groupId, long userId) {
        changeRole(actorId, groupId, userId, GroupRole.ADMIN);
    }

    public void demote(long actorId, long groupId, long userId) {
        changeRole(actorId, groupId, userId, GroupRole.MEMBER);
    }

    public void transferOwnership(long actorId, long groupId, long newOwnerId) {
        Group g = get(groupId);
        requirePermission(g, actorId, GroupRole::canChangeRoles, "Only the primary admin can transfer ownership.");
        Validation.require(actorId != newOwnerId, "You already own this group.");
        g.transferOwnership(newOwnerId);
        groups.save(g);
        events.publish(new DomainEvent.RoleChanged(groupId, newOwnerId, GroupRole.PRIMARY_ADMIN, actorId));
    }

    /** The primary admin must hand over ownership first, unless they are the last member. */
    public void leave(long userId, long groupId) {
        Group g = get(groupId);
        GroupRole role = g.roleOf(userId).orElseThrow(() -> new ServiceException("You are not a member of this group."));
        if (role == GroupRole.PRIMARY_ADMIN) {
            Validation.require(g.memberCount() == 1,
                    "Make another member primary admin before leaving, or delete the group.");
            deleteGroup(userId, groupId);
            return;
        }
        g.removeMember(userId);
        groups.save(g);
    }

    public void deleteGroup(long actorId, long groupId) {
        Group g = get(groupId);
        requirePermission(g, actorId, GroupRole::canDeleteGroup, "Only the primary admin can delete the group.");
        joinRequests.deleteWhere(r -> r.getGroupId() == groupId);
        groups.delete(groupId);
        events.publish(new DomainEvent.GroupDeleted(groupId));
    }

    // ---- helpers ---------------------------------------------------------

    private void changeRole(long actorId, long groupId, long userId, GroupRole newRole) {
        Group g = get(groupId);
        requirePermission(g, actorId, GroupRole::canChangeRoles, "Only the primary admin can change roles.");
        GroupRole current = g.roleOf(userId).orElseThrow(() -> new ServiceException("User is not a member."));
        if (current == newRole) return;
        try {
            g.changeRole(userId, newRole);
        } catch (IllegalStateException | IllegalArgumentException e) {
            throw new ServiceException(e.getMessage());
        }
        groups.save(g);
        events.publish(new DomainEvent.RoleChanged(groupId, userId, newRole, actorId));
    }

    private GroupRole requirePermission(Group g, long actorId, Predicate<GroupRole> permission, String message) {
        GroupRole role = g.roleOf(actorId).orElseThrow(() -> new ServiceException("You are not a member of this group."));
        Validation.require(permission.test(role), message);
        return role;
    }

    private JoinRequest requireRequest(long requestId) {
        return joinRequests.findById(requestId)
                .orElseThrow(() -> new ServiceException("This request was already handled."));
    }

    private static List<Group> sortedByName(List<Group> list) {
        return list.stream().sorted(Comparator.comparing(Group::getName, String.CASE_INSENSITIVE_ORDER)).toList();
    }
}
