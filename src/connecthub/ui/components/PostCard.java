package connecthub.ui.components;

import connecthub.AppContext;
import connecthub.model.Post;
import connecthub.ui.Navigator;
import connecthub.ui.Theme;
import connecthub.ui.UiSupport;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

/** Displays one post with its author, optional group, image and edit/delete actions. */
public class PostCard extends JPanel {

    public PostCard(AppContext ctx, Navigator nav, Post post, long viewerId, boolean showGroup, Runnable onChanged) {
        super(new BorderLayout(0, 10));
        setBackground(Theme.SURFACE);
        setBorder(Theme.cardBorder(12));

        long authorId = post.getAuthorId();
        String author = ctx.users().nameOf(authorId);
        Avatar avatar = new Avatar(author, ctx.media().resolve(ctx.users().profileOf(authorId).getPhotoPath()), 40);
        JLabel name = Theme.label(author, Theme.BOLD, Theme.TEXT);
        clickable(name, () -> nav.showProfile(authorId));
        clickable(avatar, () -> nav.showProfile(authorId));

        JPanel meta = new JPanel();
        meta.setLayout(new BoxLayout(meta, BoxLayout.Y_AXIS));
        meta.setOpaque(false);
        meta.add(name);
        JPanel subtitle = UiSupport.row(Theme.muted(UiSupport.timeAgo(post.getCreatedAt())));
        ((java.awt.FlowLayout) subtitle.getLayout()).setHgap(0);
        if (showGroup && post.isGroupPost()) {
            ctx.groups().find(post.getGroupId()).ifPresent(g -> {
                JLabel groupLink = Theme.label("  ·  in " + g.getName(), Theme.SMALL, Theme.PRIMARY);
                clickable(groupLink, () -> nav.showGroup(g.getId()));
                subtitle.add(groupLink);
            });
        }
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);
        meta.add(subtitle);

        JPanel header = new JPanel(new BorderLayout(10, 0));
        header.setOpaque(false);
        header.add(avatar, BorderLayout.WEST);
        header.add(meta, BorderLayout.CENTER);
        if (ctx.content().canModify(viewerId, post)) {
            header.add(UiSupport.row(
                    FlatButton.neutral("Edit", e -> edit(ctx, post, viewerId, onChanged)),
                    FlatButton.danger("Delete", e -> {
                        if (UiSupport.confirm(this, "Delete this post?")) {
                            UiSupport.run(this, () -> ctx.content().deletePost(viewerId, post.getId()), onChanged);
                        }
                    })), BorderLayout.EAST);
        }

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);
        if (!post.getText().isBlank()) {
            body.add(Theme.readOnlyText(post.getText(), Theme.BASE.deriveFont(14f)));
        }
        BufferedImage img = Images.load(ctx.media().resolve(post.getImagePath()));
        if (img != null) {
            JLabel picture = new JLabel(new ImageIcon(Images.fit(img, 520, 360)));
            picture.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
            picture.setAlignmentX(Component.LEFT_ALIGNMENT);
            body.add(picture);
        }

        add(header, BorderLayout.NORTH);
        add(body, BorderLayout.CENTER);
        add(new CommentsSection(ctx, nav, post, viewerId), BorderLayout.SOUTH);
    }

    private void edit(AppContext ctx, Post post, long viewerId, Runnable onChanged) {
        JTextArea area = Hint.area("Edit your post", 5);
        area.setText(post.getText());
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(380, 120));
        int choice = JOptionPane.showConfirmDialog(this, scroll, "Edit post",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice == JOptionPane.OK_OPTION) {
            UiSupport.run(this, () -> ctx.content().editPost(viewerId, post.getId(), area.getText()), onChanged);
        }
    }

    static void clickable(Component c, Runnable action) {
        c.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        c.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { action.run(); }
        });
    }
}
