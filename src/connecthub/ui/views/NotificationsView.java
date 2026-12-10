package connecthub.ui.views;

import connecthub.AppContext;
import connecthub.model.Notification;
import connecthub.service.Relationship;
import connecthub.ui.Navigator;
import connecthub.ui.Theme;
import connecthub.ui.UiSupport;
import connecthub.ui.components.FlatButton;
import connecthub.ui.components.ListPanel;
import connecthub.ui.components.PersonRow;

import javax.swing.JComponent;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

/** Notifications with quick actions: accept a request, open the group or profile. */
public class NotificationsView extends ViewPanel {

    private final ListPanel list = new ListPanel("You're all caught up.");

    public NotificationsView(AppContext ctx, Navigator nav) {
        super(ctx, nav);
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(Theme.title("Notifications"), BorderLayout.WEST);
        header.add(UiSupport.row(
                FlatButton.neutral("Mark all read", e -> act(() -> ctx.notifications().markAllRead(me()))),
                FlatButton.neutral("Clear all", e -> {
                    if (UiSupport.confirm(this, "Delete all notifications?")) {
                        act(() -> ctx.notifications().clear(me()));
                    }
                })), BorderLayout.EAST);
        add(header, BorderLayout.NORTH);
        add(Theme.scroll(list), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        long me = me();
        List<JComponent> rows = new ArrayList<>();
        for (Notification n : ctx.notifications().forUser(me)) {
            PersonRow row = new PersonRow(avatarOf(n.getActorId(), 40), n.getMessage(),
                    UiSupport.timeAgo(n.getCreatedAt()) + (n.isRead() ? "" : "  ·  new"),
                    () -> open(n), actionsFor(n, me).toArray(JComponent[]::new));
            if (!n.isRead()) row.setBackground(new java.awt.Color(0xF5F7FF));
            rows.add(row);
        }
        list.setItems(rows);
    }

    private List<JComponent> actionsFor(Notification n, long me) {
        List<JComponent> actions = new ArrayList<>();
        long actor = n.getActorId();
        switch (n.getType()) {
            case FRIEND_REQUEST -> {
                if (ctx.friends().relationship(me, actor) == Relationship.REQUEST_RECEIVED) {
                    actions.add(FlatButton.primary("Accept", e -> handled(n, () -> ctx.friends().acceptRequest(me, actor))));
                    actions.add(FlatButton.neutral("Decline", e -> handled(n, () -> ctx.friends().declineRequest(me, actor))));
                }
            }
            case FRIEND_ACCEPTED -> actions.add(FlatButton.secondary("View profile", e -> open(n)));
            case JOIN_REQUEST, GROUP_JOINED, GROUP_ROLE_CHANGED, GROUP_POST ->
                    actions.add(FlatButton.secondary("Open group", e -> open(n)));
            case COMMENT -> actions.add(FlatButton.secondary("View post", e -> open(n)));
        }
        return actions;
    }

    private void handled(Notification n, Runnable action) {
        act(() -> {
            action.run();
            ctx.notifications().markRead(me(), n.getId());
        });
    }

    private void open(Notification n) {
        ctx.notifications().markRead(me(), n.getId());
        nav.refreshChrome();
        if (n.getGroupId() != null) {
            nav.showGroup(n.getGroupId());
        } else if (n.getType() == connecthub.model.NotificationType.COMMENT) {
            nav.showProfile(me()); // the commented post is on your own profile
        } else {
            nav.showProfile(n.getActorId());
        }
    }
}
