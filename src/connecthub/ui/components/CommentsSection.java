package connecthub.ui.components;

import connecthub.AppContext;
import connecthub.model.Comment;
import connecthub.model.Post;
import connecthub.ui.Navigator;
import connecthub.ui.Theme;
import connecthub.ui.UiSupport;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;

/**
 * The comment area under a post: a "N comments" toggle, the comment list and a
 * reply box. It refreshes itself, so expanding it survives other changes on the post.
 */
public class CommentsSection extends JPanel {

    private static final Color BUBBLE = new Color(0xF1F3F6);

    private final AppContext ctx;
    private final Navigator nav;
    private final Post post;
    private final long viewerId;
    private final JButton toggle = new JButton();
    private final JPanel list = new JPanel();
    private final JPanel replyRow = new JPanel(new BorderLayout(8, 0));
    private boolean expanded;

    public CommentsSection(AppContext ctx, Navigator nav, Post post, long viewerId) {
        super(new BorderLayout(0, 8));
        this.ctx = ctx;
        this.nav = nav;
        this.post = post;
        this.viewerId = viewerId;
        setOpaque(false);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 0, 0, 0)));

        toggle.setFont(Theme.BOLD);
        toggle.setForeground(Theme.MUTED);
        toggle.setContentAreaFilled(false);
        toggle.setBorderPainted(false);
        toggle.setFocusPainted(false);
        toggle.setBorder(BorderFactory.createEmptyBorder());
        toggle.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        toggle.addActionListener(e -> {
            expanded = !expanded;
            reload();
        });

        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        list.setOpaque(false);

        JTextField input = Hint.field("Write a comment...");
        FlatButton send = FlatButton.secondary("Comment", null);
        send.addActionListener(e -> UiSupport.run(this,
                () -> ctx.content().addComment(viewerId, post.getId(), input.getText()),
                () -> {
                    input.setText("");
                    reload();
                }));
        input.addActionListener(e -> send.doClick());
        replyRow.setOpaque(false);
        replyRow.add(input, BorderLayout.CENTER);
        replyRow.add(send, BorderLayout.EAST);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        top.setOpaque(false);
        top.add(toggle);
        add(top, BorderLayout.NORTH);
        add(list, BorderLayout.CENTER);
        add(replyRow, BorderLayout.SOUTH);
        reload();
    }

    private void reload() {
        List<Comment> comments = ctx.content().commentsOn(viewerId, post.getId());
        int n = comments.size();
        String count = n == 0 ? "Comment" : n + (n == 1 ? " comment" : " comments");
        toggle.setText(expanded ? "Hide comments" : count);

        list.removeAll();
        if (expanded) {
            for (Comment c : comments) {
                list.add(row(c));
                list.add(Box.createVerticalStrut(6));
            }
        }
        list.setVisible(expanded);
        replyRow.setVisible(expanded && ctx.content().canView(viewerId, post));
        revalidate();
        repaint();
    }

    private JComponent row(Comment c) {
        long authorId = c.getAuthorId();
        String name = ctx.users().nameOf(authorId);
        Avatar avatar = new Avatar(name, ctx.media().resolve(ctx.users().profileOf(authorId).getPhotoPath()), 28);
        PostCard.clickable(avatar, () -> nav.showProfile(authorId));

        JLabel author = Theme.label(name, Theme.BOLD, Theme.TEXT);
        PostCard.clickable(author, () -> nav.showProfile(authorId));
        JPanel bubble = new JPanel();
        bubble.setLayout(new BoxLayout(bubble, BoxLayout.Y_AXIS));
        bubble.setBackground(BUBBLE);
        bubble.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        author.setAlignmentX(Component.LEFT_ALIGNMENT);
        bubble.add(author);
        bubble.add(Theme.readOnlyText(c.getText(), Theme.BASE));

        JPanel meta = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        meta.setOpaque(false);
        meta.add(Theme.muted(UiSupport.timeAgo(c.getCreatedAt())));
        if (ctx.content().canDeleteComment(viewerId, c)) {
            JLabel delete = Theme.label("Delete", Theme.SMALL, Theme.DANGER);
            PostCard.clickable(delete, () -> {
                if (UiSupport.confirm(this, "Delete this comment?")) {
                    UiSupport.run(this, () -> ctx.content().deleteComment(viewerId, c.getId()), this::reload);
                }
            });
            meta.add(delete);
        }

        JPanel text = new JPanel(new BorderLayout());
        text.setOpaque(false);
        text.add(bubble, BorderLayout.CENTER);
        text.add(meta, BorderLayout.SOUTH);

        JPanel row = new JPanel(new BorderLayout(8, 0));
        row.setOpaque(false);
        JPanel avatarWrap = new JPanel(new BorderLayout());
        avatarWrap.setOpaque(false);
        avatarWrap.add(avatar, BorderLayout.NORTH);
        row.add(avatarWrap, BorderLayout.WEST);
        row.add(text, BorderLayout.CENTER);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, row.getPreferredSize().height));
        return row;
    }
}
