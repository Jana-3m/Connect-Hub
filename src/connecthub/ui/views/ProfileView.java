package connecthub.ui.views;

import connecthub.AppContext;
import connecthub.model.Post;
import connecthub.model.Profile;
import connecthub.model.User;
import connecthub.service.Relationship;
import connecthub.ui.Navigator;
import connecthub.ui.Theme;
import connecthub.ui.UiSupport;
import connecthub.ui.components.FlatButton;
import connecthub.ui.components.Hint;
import connecthub.ui.components.Images;
import connecthub.ui.components.ListPanel;
import connecthub.ui.components.PersonRow;
import connecthub.ui.components.PostCard;
import connecthub.ui.dialogs.ChangePasswordDialog;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/** A user's profile. Shows edit controls on your own profile and friend actions on others'. */
public class ProfileView extends ViewPanel {

    private final long userId;
    private final JPanel header = new JPanel(new BorderLayout());
    private final ListPanel posts = new ListPanel("No posts yet.");
    private final ListPanel friends = new ListPanel("No friends yet.");

    public ProfileView(AppContext ctx, Navigator nav, long userId) {
        super(ctx, nav);
        this.userId = userId;
        header.setOpaque(false);

        JScrollPane friendsScroll = Theme.scroll(friends);
        friendsScroll.setPreferredSize(new Dimension(260, 0));
        JPanel body = new JPanel(new BorderLayout(16, 0));
        body.setOpaque(false);
        body.add(Theme.scroll(posts), BorderLayout.CENTER);
        body.add(friendsScroll, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
        add(body, BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        long me = me();
        Relationship rel = ctx.friends().relationship(me, userId);
        User user = ctx.users().find(userId).orElse(null);
        header.removeAll();
        if (user == null || rel == Relationship.BLOCKED_BY) {
            header.add(Theme.title("This profile isn't available."), BorderLayout.CENTER);
            posts.setItems(List.of());
            friends.setItems(List.of());
            header.revalidate();
            return;
        }
        header.add(buildHeader(user, ctx.users().profileOf(userId), rel), BorderLayout.CENTER);
        header.revalidate();
        header.repaint();

        List<JComponent> postCards = new ArrayList<>();
        postCards.add(Theme.heading(rel == Relationship.SELF ? "Your posts" : "Posts"));
        boolean canSeePosts = rel == Relationship.SELF || rel == Relationship.FRIENDS;
        if (canSeePosts) {
            for (Post p : ctx.content().postsBy(userId)) {
                postCards.add(new PostCard(ctx, nav, p, me, false, this::refresh));
            }
        } else {
            postCards.add(Theme.muted("Only friends can see " + user.getUsername() + "'s posts."));
        }
        posts.setItems(postCards);

        List<JComponent> friendRows = new ArrayList<>();
        List<User> list = ctx.friends().friendsOf(userId);
        friendRows.add(Theme.heading("Friends (" + list.size() + ")"));
        for (User f : list) {
            friendRows.add(new PersonRow(avatarWithStatus(f, 32), f.getUsername(), null, () -> nav.showProfile(f.getId())));
        }
        friends.setItems(friendRows);
    }

    private JComponent buildHeader(User user, Profile profile, Relationship rel) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Theme.SURFACE);
        card.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        card.add(new Cover(ctx.media().resolve(profile.getCoverPath())), BorderLayout.NORTH);

        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);
        info.add(Theme.title(user.getUsername()));
        String status = user.isOnline() ? "Online" : "Offline";
        String relation = UserActions.label(rel);
        info.add(Theme.muted(status + (relation.isEmpty() ? "" : "  ·  " + relation)
                + "  ·  Born " + user.getDateOfBirth().format(DateTimeFormatter.ofPattern("d MMM yyyy"))));
        JTextArea bio = Theme.readOnlyText(profile.getBio(), Theme.BASE);
        bio.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));
        info.add(bio);

        List<JComponent> actions = rel == Relationship.SELF ? ownActions() : UserActions.forUser(ctx, this, me(), userId, this::act);
        JPanel buttons = UiSupport.row(actions.toArray(JComponent[]::new));

        JPanel row = new JPanel(new BorderLayout(14, 0));
        row.setOpaque(false);
        row.setBorder(Theme.padding(14));
        row.add(avatarOf(userId, 88).withStatus(user.isOnline()), BorderLayout.WEST);
        row.add(info, BorderLayout.CENTER);
        row.add(buttons, BorderLayout.SOUTH);
        card.add(row, BorderLayout.CENTER);
        return card;
    }

    private List<JComponent> ownActions() {
        long me = me();
        return List.of(
                FlatButton.secondary("Change photo", e -> pickImage(path -> ctx.users().updatePhoto(me, path))),
                FlatButton.secondary("Change cover", e -> pickImage(path -> ctx.users().updateCover(me, path))),
                FlatButton.secondary("Edit bio", e -> editBio(me)),
                FlatButton.neutral("Change password", e -> new ChangePasswordDialog(this, ctx.auth()).setVisible(true)));
    }

    private void pickImage(java.util.function.Consumer<String> save) {
        File file = UiSupport.chooseImage(this);
        if (file != null) {
            act(() -> save.accept(ctx.media().importImage(file)));
        }
    }

    private void editBio(long me) {
        JTextArea area = Hint.area("Tell people about yourself", 4);
        area.setText(ctx.users().profileOf(me).getBio());
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(360, 100));
        if (JOptionPane.showConfirmDialog(this, scroll, "Edit bio", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            act(() -> ctx.users().updateBio(me, area.getText()));
        }
    }

    /** Cover image, or a soft gradient when there is none. */
    private static final class Cover extends JPanel {
        private final BufferedImage image;
        private BufferedImage scaled;

        Cover(File file) {
            this.image = Images.load(file);
            setPreferredSize(new Dimension(0, 170));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            if (image == null) {
                g2.setPaint(new GradientPaint(0, 0, Theme.PRIMARY, getWidth(), getHeight(), new Color(0x91A7FF)));
                g2.fillRect(0, 0, getWidth(), getHeight());
                return;
            }
            if (scaled == null || scaled.getWidth() != getWidth() || scaled.getHeight() != getHeight()) {
                scaled = Images.cover(image, Math.max(1, getWidth()), Math.max(1, getHeight()));
            }
            g2.drawImage(scaled, 0, 0, null);
        }
    }
}
