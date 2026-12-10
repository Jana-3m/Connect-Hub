package connecthub.ui.views;

import connecthub.AppContext;
import connecthub.model.Group;
import connecthub.ui.Navigator;
import connecthub.ui.Theme;
import connecthub.ui.components.Avatar;
import connecthub.ui.components.FlatButton;
import connecthub.ui.components.ListPanel;
import connecthub.ui.components.PersonRow;
import connecthub.ui.dialogs.CreateGroupDialog;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

/** Your groups, suggested groups and creating a new one. */
public class GroupsView extends ViewPanel {

    private final ListPanel list = new ListPanel("");

    public GroupsView(AppContext ctx, Navigator nav) {
        super(ctx, nav);
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(Theme.title("Groups"), BorderLayout.WEST);
        header.add(FlatButton.primary("Create group", e -> {
            CreateGroupDialog dialog = new CreateGroupDialog(this, ctx, me());
            dialog.setVisible(true);
            dialog.createdGroup().ifPresent(g -> nav.showGroup(g.getId()));
        }), BorderLayout.EAST);
        add(header, BorderLayout.NORTH);
        add(Theme.scroll(list), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        long me = me();
        List<JComponent> items = new ArrayList<>();
        items.add(section("Your groups"));
        List<Group> mine = ctx.groups().groupsOf(me);
        if (mine.isEmpty()) items.add(Theme.muted("You're not in any group yet."));
        for (Group g : mine) {
            items.add(row(g, me, List.of(FlatButton.secondary("Open", e -> nav.showGroup(g.getId())))));
        }

        items.add(section("Suggested for you"));
        List<Group> suggested = ctx.groups().suggestions(me, 10);
        if (suggested.isEmpty()) items.add(Theme.muted("No suggestions right now."));
        for (Group g : suggested) {
            items.add(row(g, me, GroupActions.membership(ctx, this, g, me, this::act)));
        }
        list.setItems(items);
    }

    private JComponent row(Group g, long me, List<JComponent> actions) {
        return new PersonRow(new Avatar(g.getName(), ctx.media().resolve(g.getPhotoPath()), 44),
                g.getName(), GroupActions.subtitle(g, me), () -> nav.showGroup(g.getId()),
                actions.toArray(JComponent[]::new));
    }

    private static JComponent section(String text) {
        JLabel label = Theme.heading(text);
        label.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));
        return label;
    }
}
