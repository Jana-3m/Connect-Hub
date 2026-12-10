package connecthub.ui;

import connecthub.AppContext;
import connecthub.model.User;
import connecthub.ui.components.Avatar;
import connecthub.ui.components.FlatButton;
import connecthub.ui.components.Hint;
import connecthub.ui.views.FeedView;
import connecthub.ui.views.FriendsView;
import connecthub.ui.views.GroupView;
import connecthub.ui.views.GroupsView;
import connecthub.ui.views.NotificationsView;
import connecthub.ui.views.ProfileView;
import connecthub.ui.views.SearchView;
import connecthub.ui.views.ViewPanel;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.LinkedHashMap;
import java.util.Map;

/** The main window: top bar, side navigation and the current screen. */
public class MainFrame extends JFrame implements Navigator {

    private static final int POLL_MS = 4000;

    private final AppContext ctx;
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final Map<String, ViewPanel> views = new LinkedHashMap<>();
    private final Map<String, JButton> navButtons = new LinkedHashMap<>();
    private final JButton notificationsButton;
    private final JPanel avatarHolder = new JPanel(new BorderLayout());
    private ViewPanel current;
    private long lastUnread = -1;

    public MainFrame(AppContext ctx) {
        super("Connect Hub");
        this.ctx = ctx;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosed(WindowEvent e) {
                ctx.auth().logout();
                System.exit(0);
            }
        });

        register("feed", new FeedView(ctx, this));
        register("friends", new FriendsView(ctx, this));
        register("groups", new GroupsView(ctx, this));
        register("notifications", new NotificationsView(ctx, this));
        register("search", new SearchView(ctx, this));

        notificationsButton = navButton("Notifications", this::showNotifications);
        JPanel side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBackground(Theme.SURFACE);
        side.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.BORDER), Theme.padding(12)));
        side.add(addNav("feed", navButton("Home", this::showFeed)));
        side.add(addNav("profile", navButton("My profile", () -> showProfile(me().getId()))));
        side.add(addNav("friends", navButton("Friends", this::showFriends)));
        side.add(addNav("groups", navButton("Groups", this::showGroups)));
        side.add(addNav("notifications", notificationsButton));
        side.add(Box.createVerticalGlue());
        side.setPreferredSize(new Dimension(190, 0));

        JPanel root = new JPanel(new BorderLayout());
        root.add(topBar(), BorderLayout.NORTH);
        root.add(side, BorderLayout.WEST);
        root.add(content, BorderLayout.CENTER);
        setContentPane(root);

        setSize(1180, 780);
        setMinimumSize(new Dimension(960, 620));
        setLocationRelativeTo(null);

        refreshChrome();
        showFeed();
        new Timer(POLL_MS, e -> refreshChrome()).start();
    }

    // ---- Navigator -------------------------------------------------------

    @Override public void showFeed() { show("feed"); }

    @Override public void showFriends() { show("friends"); }

    @Override public void showGroups() { show("groups"); }

    @Override public void showNotifications() { show("notifications"); }

    @Override
    public void showProfile(long userId) {
        register("profile", new ProfileView(ctx, this, userId));
        show("profile");
        highlight(userId == me().getId() ? "profile" : null);
    }

    @Override
    public void showGroup(long groupId) {
        register("group", new GroupView(ctx, this, groupId));
        show("group");
        highlight("groups");
    }

    @Override
    public void search(String query) {
        SearchView view = (SearchView) views.get("search");
        show("search");
        view.setQuery(query);
    }

    @Override
    public void refreshChrome() {
        long unread = ctx.notifications().unreadCount(me().getId());
        notificationsButton.setText(unread > 0 ? "Notifications (" + unread + ")" : "Notifications");
        if (lastUnread >= 0 && unread > lastUnread && current instanceof NotificationsView) {
            current.refresh();
        }
        lastUnread = unread;
        avatarHolder.removeAll();
        User me = me();
        avatarHolder.add(new Avatar(me.getUsername(),
                ctx.media().resolve(ctx.users().profileOf(me.getId()).getPhotoPath()), 32), BorderLayout.CENTER);
        avatarHolder.revalidate();
        avatarHolder.repaint();
    }

    // ---- layout ----------------------------------------------------------

    private JPanel topBar() {
        JTextField search = Hint.field("Search people and groups");
        search.setPreferredSize(new Dimension(320, 34));
        search.addActionListener(e -> search(search.getText()));

        JPanel bar = new JPanel(new BorderLayout(16, 0));
        bar.setBackground(Theme.SURFACE);
        bar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER), Theme.padding(10)));
        bar.add(Theme.label("  Connect Hub", Theme.TITLE, Theme.PRIMARY), BorderLayout.WEST);
        JPanel center = UiSupport.row(search, FlatButton.secondary("Search", e -> search(search.getText())));
        bar.add(center, BorderLayout.CENTER);

        avatarHolder.setOpaque(false);
        avatarHolder.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        avatarHolder.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) { showProfile(me().getId()); }
        });
        bar.add(UiSupport.row(avatarHolder, Theme.label(me().getUsername(), Theme.BOLD, Theme.TEXT),
                FlatButton.neutral("Log out", e -> logout())), BorderLayout.EAST);
        return bar;
    }

    private JButton navButton(String text, Runnable action) {
        FlatButton button = new FlatButton(text, FlatButton.Style.NEUTRAL, e -> action.run());
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        return button;
    }

    private Component addNav(String key, JButton button) {
        navButtons.put(key, button);
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));
        wrap.add(button);
        wrap.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        wrap.setAlignmentX(Component.LEFT_ALIGNMENT);
        return wrap;
    }

    private void register(String key, ViewPanel view) {
        ViewPanel old = views.put(key, view);
        if (old != null) content.remove(old);
        content.add(view, key);
    }

    private void show(String key) {
        current = views.get(key);
        current.refresh();
        cards.show(content, key);
        highlight(key);
    }

    private void highlight(String key) {
        navButtons.forEach((k, b) -> b.setFont(k.equals(key) ? Theme.BOLD.deriveFont(14f) : Theme.BASE.deriveFont(14f)));
        navButtons.forEach((k, b) -> b.setForeground(k.equals(key) ? Theme.PRIMARY : Theme.TEXT));
    }

    private void logout() {
        ctx.auth().logout();
        // dispose without the exit-on-close behaviour
        for (var l : getWindowListeners()) removeWindowListener(l);
        dispose();
        new LoginFrame(ctx).setVisible(true);
    }

    private User me() {
        return ctx.auth().requireCurrentUser();
    }
}
