package connecthub.ui.views;

import connecthub.AppContext;
import connecthub.model.FriendRequest;
import connecthub.model.User;
import connecthub.ui.Navigator;
import connecthub.ui.Theme;
import connecthub.ui.UiSupport;
import connecthub.ui.components.FlatButton;
import connecthub.ui.components.ListPanel;
import connecthub.ui.components.PersonRow;
import connecthub.ui.components.Tabs;

import javax.swing.JComponent;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

/** Friends, incoming requests, suggestions and blocked users in tabs. */
public class FriendsView extends ViewPanel {

    private final Tabs tabs = new Tabs();
    private final ListPanel friends = new ListPanel("You haven't added any friends yet.");
    private final ListPanel requests = new ListPanel("No pending friend requests.");
    private final ListPanel suggestions = new ListPanel("No suggestions right now.");
    private final ListPanel blocked = new ListPanel("You haven't blocked anyone.");

    public FriendsView(AppContext ctx, Navigator nav) {
        super(ctx, nav);
        tabs.addTab("Friends", Theme.scroll(friends));
        tabs.addTab("Requests", Theme.scroll(requests));
        tabs.addTab("Suggestions", Theme.scroll(suggestions));
        tabs.addTab("Blocked", Theme.scroll(blocked));
        add(Theme.title("Friends"), BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        long me = me();

        List<JComponent> friendRows = new ArrayList<>();
        for (User f : ctx.friends().friendsOf(me)) {
            friendRows.add(new PersonRow(avatarWithStatus(f, 40), f.getUsername(), f.isOnline() ? "Online" : "Offline",
                    () -> nav.showProfile(f.getId()),
                    UserActions.forUser(ctx, this, me, f.getId(), this::act).toArray(JComponent[]::new)));
        }
        friends.setItems(friendRows);

        List<JComponent> requestRows = new ArrayList<>();
        for (FriendRequest r : ctx.friends().incomingRequests(me)) {
            long sender = r.getSenderId();
            requestRows.add(new PersonRow(avatarOf(sender, 40), ctx.users().nameOf(sender),
                    "Sent " + UiSupport.timeAgo(r.getCreatedAt()), () -> nav.showProfile(sender),
                    FlatButton.primary("Accept", e -> act(() -> ctx.friends().acceptRequest(me, sender))),
                    FlatButton.neutral("Decline", e -> act(() -> ctx.friends().declineRequest(me, sender)))));
        }
        requests.setItems(requestRows);
        tabs.setTitleAt(1, requestRows.isEmpty() ? "Requests" : "Requests (" + requestRows.size() + ")");

        List<JComponent> suggestionRows = new ArrayList<>();
        for (User u : ctx.friends().suggestions(me, 20)) {
            int mutual = ctx.friends().mutualFriendCount(me, u.getId());
            suggestionRows.add(new PersonRow(avatarOf(u.getId(), 40), u.getUsername(),
                    mutual > 0 ? mutual + " mutual friend" + (mutual == 1 ? "" : "s") : "New to you",
                    () -> nav.showProfile(u.getId()),
                    FlatButton.primary("Add friend", e -> act(() -> ctx.friends().sendRequest(me, u.getId())))));
        }
        suggestions.setItems(suggestionRows);

        List<JComponent> blockedRows = new ArrayList<>();
        for (User u : ctx.friends().blockedBy(me)) {
            blockedRows.add(new PersonRow(avatarOf(u.getId(), 40), u.getUsername(), null, null,
                    FlatButton.neutral("Unblock", e -> act(() -> ctx.friends().unblock(me, u.getId())))));
        }
        blocked.setItems(blockedRows);
    }
}
