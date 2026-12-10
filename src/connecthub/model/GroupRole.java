package connecthub.model;

/**
 * Roles inside a group. Each role knows what it is allowed to do, so permission
 * checks live in one place instead of string comparisons spread across the app.
 */
public enum GroupRole {

    PRIMARY_ADMIN("Primary Admin", 3) {
        @Override public boolean canChangeRoles() { return true; }
        @Override public boolean canDeleteGroup() { return true; }
    },
    ADMIN("Admin", 2),
    MEMBER("Member", 1) {
        @Override public boolean canManageMembers() { return false; }
        @Override public boolean canModeratePosts() { return false; }
    };

    private final String displayName;
    private final int rank;

    GroupRole(String displayName, int rank) {
        this.displayName = displayName;
        this.rank = rank;
    }

    /** Approve/decline join requests and remove lower-ranked members. */
    public boolean canManageMembers() { return true; }

    /** Edit or delete other members' posts. */
    public boolean canModeratePosts() { return true; }

    /** Promote, demote and transfer ownership. */
    public boolean canChangeRoles() { return false; }

    public boolean canDeleteGroup() { return false; }

    public boolean outranks(GroupRole other) {
        return rank > other.rank;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
