package connecthub.ui.views;

import connecthub.AppContext;
import connecthub.model.Post;
import connecthub.model.Story;
import connecthub.model.User;
import connecthub.ui.Navigator;
import connecthub.ui.Theme;
import connecthub.ui.UiSupport;
import connecthub.ui.components.Avatar;
import connecthub.ui.components.Composer;
import connecthub.ui.components.FlatButton;
import connecthub.ui.components.Images;
import connecthub.ui.components.ListPanel;
import connecthub.ui.components.PersonRow;
import connecthub.ui.components.PostCard;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Home screen: composer, stories, news feed and a sidebar with friends and suggestions. */
public class FeedView extends ViewPanel {

    private final Composer composer;
    private final ListPanel column = new ListPanel("");
    private final ListPanel sidebar = new ListPanel("");

    public FeedView(AppContext ctx, Navigator nav) {
        super(ctx, nav);
        composer = new Composer(ctx.media(), "What's on your mind?")
                .addAction("Add to story", FlatButton.Style.SECONDARY,
                        (text, img) -> ctx.content().createStory(me(), text, img), this::refresh)
                .addAction("Post", FlatButton.Style.PRIMARY,
                        (text, img) -> ctx.content().createPost(me(), text, img), this::refresh);

        JScrollPane sideScroll = Theme.scroll(sidebar);
        sideScroll.setPreferredSize(new Dimension(280, 0));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(Theme.title("News feed"), BorderLayout.WEST);
        header.add(FlatButton.neutral("Refresh", e -> refresh()), BorderLayout.EAST);

        JPanel body = new JPanel(new BorderLayout(16, 0));
        body.setOpaque(false);
        body.add(Theme.scroll(column), BorderLayout.CENTER);
        body.add(sideScroll, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
        add(body, BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        long me = me();
        List<JComponent> items = new ArrayList<>();
        items.add(composer);
        items.add(storiesCard(me));
        List<Post> feed = ctx.content().newsFeed(me);
        if (feed.isEmpty()) {
            JLabel empty = Theme.muted("No posts yet. Add friends or join groups to fill your feed.");
            empty.setBorder(Theme.padding(20));
            items.add(empty);
        }
        for (Post post : feed) {
            items.add(new PostCard(ctx, nav, post, me, true, this::refresh));
        }
        column.setItems(items);
        sidebar.setItems(sidebarItems(me));
    }

    private JComponent storiesCard(long me) {
        JPanel card = Theme.card(new BorderLayout(0, 8));
        card.add(Theme.heading("Stories"), BorderLayout.NORTH);

        // one bubble per author, showing their newest story first
        Map<Long, List<Story>> byAuthor = new LinkedHashMap<>();
        for (Story s : ctx.content().activeStories(me)) {
            byAuthor.computeIfAbsent(s.getAuthorId(), k -> new ArrayList<>()).add(s);
        }
        JPanel strip = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        strip.setOpaque(false);
        if (byAuthor.isEmpty()) {
            strip.add(Theme.muted("No stories in the last 24 hours."));
        }
        byAuthor.forEach((authorId, stories) -> strip.add(storyBubble(authorId, stories)));
        card.add(strip, BorderLayout.CENTER);
        return card;
    }

    private JComponent storyBubble(long authorId, List<Story> stories) {
        JPanel bubble = new JPanel();
        bubble.setLayout(new BoxLayout(bubble, BoxLayout.Y_AXIS));
        bubble.setOpaque(false);
        Avatar avatar = avatarOf(authorId, 56).withRing(Theme.PRIMARY);
        avatar.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel name = Theme.label(authorId == me() ? "You" : ctx.users().nameOf(authorId), Theme.SMALL, Theme.TEXT);
        name.setAlignmentX(Component.CENTER_ALIGNMENT);
        bubble.add(avatar);
        bubble.add(name);
        bubble.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bubble.setToolTipText(stories.size() + " story(ies)");
        bubble.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { showStories(stories); }
        });
        return bubble;
    }

    private void showStories(List<Story> stories) {
        for (int i = 0; i < stories.size(); i++) {
            Story story = stories.get(i);
            JPanel panel = new JPanel(new BorderLayout(0, 8));
            panel.add(Theme.muted(ctx.users().nameOf(story.getAuthorId()) + "  ·  "
                    + UiSupport.timeAgo(story.getCreatedAt()) + "  ·  " + (i + 1) + "/" + stories.size()), BorderLayout.NORTH);
            BufferedImage img = Images.load(ctx.media().resolve(story.getImagePath()));
            if (img != null) panel.add(new JLabel(new ImageIcon(Images.fit(img, 420, 420))), BorderLayout.CENTER);
            if (!story.getText().isBlank()) {
                JTextArea text = Theme.readOnlyText(story.getText(), Theme.BASE.deriveFont(15f));
                text.setColumns(30);
                panel.add(text, BorderLayout.SOUTH);
            }
            boolean mine = story.isAuthoredBy(me());
            boolean last = i == stories.size() - 1;
            Object[] options = mine
                    ? new Object[]{last ? "Close" : "Next", "Delete story"}
                    : new Object[]{last ? "Close" : "Next"};
            int choice = JOptionPane.showOptionDialog(this, panel, "Story", JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
            if (choice == 1) {
                act(() -> ctx.content().deleteStory(me(), story.getId()));
                return;
            }
            if (choice != 0) return;
        }
    }

    private List<JComponent> sidebarItems(long me) {
        List<JComponent> items = new ArrayList<>();
        items.add(Theme.heading("Friends"));
        List<User> friends = ctx.friends().friendsOf(me);
        if (friends.isEmpty()) items.add(Theme.muted("No friends yet."));
        friends.stream().limit(8).forEach(f -> items.add(new PersonRow(avatarWithStatus(f, 32), f.getUsername(),
                f.isOnline() ? "Online" : "Offline", () -> nav.showProfile(f.getId()))));

        JLabel suggestions = Theme.heading("People you may know");
        suggestions.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        items.add(suggestions);
        List<User> people = ctx.friends().suggestions(me, 5);
        if (people.isEmpty()) items.add(Theme.muted("No suggestions right now."));
        for (User u : people) {
            int mutual = ctx.friends().mutualFriendCount(me, u.getId());
            items.add(new PersonRow(avatarOf(u.getId(), 32), u.getUsername(),
                    mutual > 0 ? mutual + " mutual" : null, () -> nav.showProfile(u.getId()),
                    FlatButton.secondary("Add", e -> act(() -> ctx.friends().sendRequest(me, u.getId())))));
        }
        return items;
    }
}
