package connecthub.ui.views;

import connecthub.AppContext;
import connecthub.model.Group;
import connecthub.model.User;
import connecthub.ui.Navigator;
import connecthub.ui.Theme;
import connecthub.ui.components.Avatar;
import connecthub.ui.components.FlatButton;
import connecthub.ui.components.ListPanel;
import connecthub.ui.components.PersonRow;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

/** Search results for people and groups. */
public class SearchView extends ViewPanel {

    private final JLabel title = Theme.title("Search");
    private final ListPanel results = new ListPanel("");
    private String query = "";

    public SearchView(AppContext ctx, Navigator nav) {
        super(ctx, nav);
        add(title, BorderLayout.NORTH);
        add(Theme.scroll(results), BorderLayout.CENTER);
    }

    public void setQuery(String query) {
        this.query = query == null ? "" : query.trim();
        refresh();
    }

    @Override
    public void refresh() {
        long me = me();
        title.setText(query.isEmpty() ? "Search" : "Results for \"" + query + "\"");
        List<JComponent> items = new ArrayList<>();

        items.add(section("People"));
        List<User> people = ctx.users().search(me, query);
        if (people.isEmpty()) items.add(Theme.muted("No people found."));
        for (User u : people) {
            items.add(new PersonRow(avatarWithStatus(u, 40), u.getUsername(),
                    UserActions.label(ctx.friends().relationship(me, u.getId())),
                    () -> nav.showProfile(u.getId()),
                    withView(UserActions.forUser(ctx, this, me, u.getId(), this::act),
                            () -> nav.showProfile(u.getId()))));
        }

        items.add(section("Groups"));
        List<Group> groups = ctx.groups().search(query);
        if (groups.isEmpty()) items.add(Theme.muted("No groups found."));
        for (Group g : groups) {
            items.add(new PersonRow(new Avatar(g.getName(), ctx.media().resolve(g.getPhotoPath()), 40),
                    g.getName(), GroupActions.subtitle(g, me), () -> nav.showGroup(g.getId()),
                    withView(GroupActions.membership(ctx, this, g, me, this::act), () -> nav.showGroup(g.getId()))));
        }
        results.setItems(items);
    }

    private static JComponent[] withView(List<JComponent> actions, Runnable open) {
        List<JComponent> all = new ArrayList<>();
        all.add(FlatButton.neutral("View", e -> open.run()));
        all.addAll(actions);
        return all.toArray(JComponent[]::new);
    }

    private static JComponent section(String text) {
        JLabel label = Theme.heading(text);
        label.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));
        return label;
    }
}
