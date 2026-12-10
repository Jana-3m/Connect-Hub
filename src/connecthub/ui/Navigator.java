package connecthub.ui;

/**
 * Navigation between screens. Views depend on this interface, not on the
 * main window, so they stay independent of how screens are arranged.
 */
public interface Navigator {

    void showFeed();

    void showProfile(long userId);

    void showFriends();

    void showGroups();

    void showGroup(long groupId);

    void showNotifications();

    void search(String query);

    /** Refreshes badges and counters in the shell after something changed. */
    void refreshChrome();
}
