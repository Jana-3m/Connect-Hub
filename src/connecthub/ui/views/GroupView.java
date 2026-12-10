package connecthub.ui.views;

import connecthub.AppContext;
import connecthub.model.Group;
import connecthub.model.GroupRole;
import connecthub.model.JoinRequest;
import connecthub.model.Membership;
import connecthub.model.Post;
import connecthub.ui.Navigator;
import connecthub.ui.Theme;
import connecthub.ui.UiSupport;
import connecthub.ui.components.Avatar;
import connecthub.ui.components.Composer;
import connecthub.ui.components.FlatButton;
import connecthub.ui.components.Hint;
import connecthub.ui.components.ListPanel;
import connecthub.ui.components.PersonRow;
import connecthub.ui.components.PostCard;
import connecthub.ui.components.Tabs;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** One group: posts, members with role management, and join requests for admins. */
public class GroupView extends ViewPanel {

    private final long groupId;
    private final JPanel header = new JPanel(new BorderLayout());
    private final Tabs tabs = new Tabs();
    private final ListPanel posts = new ListPanel("No posts in this group yet.");
    private final ListPanel members = new ListPanel("");
    private final ListPanel requests = new ListPanel("No pending requests.");
    private final Composer composer;

    public GroupView(AppContext ctx, Navigator nav, long groupId) {
        super(ctx, nav);
        this.groupId = groupId;
        header.setOpaque(false);
        composer = new Composer(ctx.media(), "Write something to the group...")
                .addAction("Post", FlatButton.Style.PRIMARY,
                        (text, img) -> ctx.content().createGroupPost(me(), groupId, text, img), this::refresh);
        add(header, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        Optional<Group> found = ctx.groups().find(groupId);
        if (found.isEmpty()) {
            header.removeAll();
            header.add(Theme.title("This group no longer exists."), BorderLayout.CENTER);
            tabs.removeAll();
            header.revalidate();
            return;
        }
        Group group = found.get();
        long me = me();
        Optional<GroupRole> myRole = group.roleOf(me);

        header.removeAll();
        header.add(buildHeader(group, me, myRole), BorderLayout.CENTER);
        header.revalidate();
        header.repaint();

        int selected = Math.max(0, tabs.getSelectedIndex());
        tabs.removeAll();
        if (myRole.isPresent()) {
            List<JComponent> items = new ArrayList<>();
            items.add(composer);
            for (Post p : ctx.content().groupPosts(groupId)) {
                items.add(new PostCard(ctx, nav, p, me, false, this::refresh));
            }
            posts.setItems(items);
            tabs.addTab("Posts", Theme.scroll(posts));
        } else {
            ListPanel locked = new ListPanel("Join this group to see and write posts.");
            locked.setItems(List.of());
            tabs.addTab("Posts", Theme.scroll(locked));
        }

        members.setItems(memberRows(group, me, myRole.orElse(null)));
        tabs.addTab("Members (" + group.memberCount() + ")", Theme.scroll(members));

        if (myRole.map(GroupRole::canManageMembers).orElse(false)) {
            List<JoinRequest> pending = ctx.groups().pendingRequests(me, groupId);
            List<JComponent> rows = new ArrayList<>();
            for (JoinRequest r : pending) {
                long uid = r.getUserId();
                rows.add(new PersonRow(avatarOf(uid, 40), ctx.users().nameOf(uid),
                        "Requested " + UiSupport.timeAgo(r.getCreatedAt()), () -> nav.showProfile(uid),
                        FlatButton.primary("Approve", e -> act(() -> ctx.groups().approveRequest(me, r.getId()))),
                        FlatButton.neutral("Decline", e -> act(() -> ctx.groups().declineRequest(me, r.getId())))));
            }
            requests.setItems(rows);
            tabs.addTab(pending.isEmpty() ? "Requests" : "Requests (" + pending.size() + ")", Theme.scroll(requests));
        }
        tabs.setSelectedIndex(Math.min(selected, tabs.getTabCount() - 1));
    }

    private JComponent buildHeader(Group group, long me, Optional<GroupRole> myRole) {
        JPanel card = Theme.card(new BorderLayout(14, 0));
        card.add(new Avatar(group.getName(), ctx.media().resolve(group.getPhotoPath()), 72), BorderLayout.WEST);

        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);
        info.add(Theme.title(group.getName()));
        info.add(Theme.muted(GroupActions.subtitle(group, me)));
        if (!group.getDescription().isBlank()) {
            JTextArea desc = Theme.readOnlyText(group.getDescription(), Theme.BASE);
            desc.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));
            info.add(desc);
        }
        card.add(info, BorderLayout.CENTER);

        List<JComponent> buttons = new ArrayList<>(GroupActions.membership(ctx, this, group, me, this::act));
        if (myRole.map(GroupRole::canManageMembers).orElse(false)) {
            buttons.add(FlatButton.secondary("Edit details", e -> editDetails(group, me)));
        }
        if (myRole.map(GroupRole::canDeleteGroup).orElse(false)) {
            buttons.add(FlatButton.danger("Delete group", e -> {
                if (UiSupport.confirm(this, "Delete " + group.getName() + " and all its posts? This can't be undone.")) {
                    UiSupport.run(this, () -> ctx.groups().deleteGroup(me, groupId), nav::showGroups);
                }
            }));
        }
        card.add(UiSupport.row(buttons.toArray(JComponent[]::new)), BorderLayout.SOUTH);
        return card;
    }

    private List<JComponent> memberRows(Group group, long me, GroupRole myRole) {
        List<JComponent> rows = new ArrayList<>();
        List<Membership> sorted = group.getMembers().stream()
                .sorted(Comparator.comparing((Membership m) -> m.getRole().ordinal())
                        .thenComparing(m -> ctx.users().nameOf(m.getUserId()), String.CASE_INSENSITIVE_ORDER))
                .toList();
        for (Membership m : sorted) {
            long uid = m.getUserId();
            List<JComponent> actions = new ArrayList<>();
            if (myRole != null && uid != me) {
                GroupRole role = m.getRole();
                if (myRole.canChangeRoles() && role == GroupRole.MEMBER) {
                    actions.add(FlatButton.secondary("Make admin", e -> act(() -> ctx.groups().promote(me, groupId, uid))));
                }
                if (myRole.canChangeRoles() && role == GroupRole.ADMIN) {
                    actions.add(FlatButton.neutral("Remove admin", e -> act(() -> ctx.groups().demote(me, groupId, uid))));
                }
                if (myRole.canChangeRoles()) {
                    actions.add(FlatButton.neutral("Make owner", e -> {
                        if (UiSupport.confirm(this, "Make " + ctx.users().nameOf(uid)
                                + " the primary admin? You will become an admin.")) {
                            act(() -> ctx.groups().transferOwnership(me, groupId, uid));
                        }
                    }));
                }
                if (myRole.canManageMembers() && myRole.outranks(role)) {
                    actions.add(FlatButton.danger("Remove", e -> {
                        if (UiSupport.confirm(this, "Remove " + ctx.users().nameOf(uid) + " from the group?")) {
                            act(() -> ctx.groups().removeMember(me, groupId, uid));
                        }
                    }));
                }
            }
            String name = ctx.users().nameOf(uid) + (uid == me ? " (you)" : "");
            rows.add(new PersonRow(avatarOf(uid, 40), name, m.getRole().getDisplayName(),
                    () -> nav.showProfile(uid), actions.toArray(JComponent[]::new)));
        }
        return rows;
    }

    private void editDetails(Group group, long me) {
        JTextArea description = Hint.area("Description", 4);
        description.setText(group.getDescription());
        File[] photo = new File[1];
        FlatButton choose = FlatButton.neutral("Choose photo...", null);
        choose.addActionListener(e -> {
            photo[0] = UiSupport.chooseImage(this);
            if (photo[0] != null) choose.setText(photo[0].getName());
        });
        JScrollPane scroll = new JScrollPane(description);
        scroll.setPreferredSize(new Dimension(340, 90));
        JPanel form = new JPanel(new BorderLayout(0, 8));
        form.add(scroll, BorderLayout.CENTER);
        form.add(UiSupport.row(Theme.muted("Group photo:"), choose), BorderLayout.SOUTH);
        if (JOptionPane.showConfirmDialog(this, form, "Edit group", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            act(() -> ctx.groups().updateDetails(me, groupId, description.getText(),
                    photo[0] == null ? null : ctx.media().importImage(photo[0])));
        }
    }
}
