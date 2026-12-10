package connecthub.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * A group and its member list. The group protects its own invariants:
 * one member entry per user and exactly one primary admin.
 */
public class Group extends Entity {

    private String name;
    private String description;
    private String photoPath;
    private LocalDateTime createdAt;
    private final List<Membership> members = new ArrayList<>();

    private Group() {
        // for JSON
    }

    public Group(String name, String description, String photoPath, long creatorId) {
        this.name = Objects.requireNonNull(name).trim();
        this.description = description == null ? "" : description.trim();
        this.photoPath = photoPath == null || photoPath.isBlank() ? null : photoPath;
        this.createdAt = LocalDateTime.now();
        members.add(new Membership(creatorId, GroupRole.PRIMARY_ADMIN));
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<Membership> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public int memberCount() {
        return members.size();
    }

    public Optional<Membership> membershipOf(long userId) {
        return members.stream().filter(m -> m.getUserId() == userId).findFirst();
    }

    public Optional<GroupRole> roleOf(long userId) {
        return membershipOf(userId).map(Membership::getRole);
    }

    public boolean isMember(long userId) {
        return membershipOf(userId).isPresent();
    }

    public long primaryAdminId() {
        return members.stream()
                .filter(m -> m.getRole() == GroupRole.PRIMARY_ADMIN)
                .mapToLong(Membership::getUserId)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Group has no primary admin"));
    }

    public void addMember(long userId) {
        if (isMember(userId)) {
            throw new IllegalStateException("User is already a member");
        }
        members.add(new Membership(userId, GroupRole.MEMBER));
    }

    public void removeMember(long userId) {
        Membership m = membershipOf(userId)
                .orElseThrow(() -> new IllegalStateException("User is not a member"));
        if (m.getRole() == GroupRole.PRIMARY_ADMIN) {
            throw new IllegalStateException("Transfer ownership before the primary admin leaves");
        }
        members.remove(m);
    }

    /** Changes a member's role between ADMIN and MEMBER. */
    public void changeRole(long userId, GroupRole newRole) {
        if (newRole == GroupRole.PRIMARY_ADMIN) {
            throw new IllegalArgumentException("Use transferOwnership to choose a new primary admin");
        }
        Membership m = membershipOf(userId)
                .orElseThrow(() -> new IllegalStateException("User is not a member"));
        if (m.getRole() == GroupRole.PRIMARY_ADMIN) {
            throw new IllegalStateException("The primary admin's role can only change by transferring ownership");
        }
        m.changeRole(newRole);
    }

    public void transferOwnership(long newOwnerId) {
        Membership next = membershipOf(newOwnerId)
                .orElseThrow(() -> new IllegalStateException("User is not a member"));
        membershipOf(primaryAdminId()).ifPresent(m -> m.changeRole(GroupRole.ADMIN));
        next.changeRole(GroupRole.PRIMARY_ADMIN);
    }

    public void updateDetails(String description, String photoPath) {
        if (description != null) this.description = description.trim();
        if (photoPath != null && !photoPath.isBlank()) this.photoPath = photoPath;
    }

    @Override
    public String toString() {
        return name;
    }
}
