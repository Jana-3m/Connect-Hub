package connecthub.ui.views;

import connecthub.AppContext;
import connecthub.model.Group;
import connecthub.model.GroupRole;
import connecthub.ui.UiSupport;
import connecthub.ui.components.FlatButton;

import javax.swing.JComponent;
import java.awt.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

/** The join / cancel / leave buttons for a group, shared by several screens. */
final class GroupActions {

    private GroupActions() {
    }

    static List<JComponent> membership(AppContext ctx, Component parent, Group group, long me,
                                       Consumer<Runnable> act) {
        List<JComponent> buttons = new ArrayList<>();
        Optional<GroupRole> role = group.roleOf(me);
        if (role.isEmpty()) {
            if (ctx.groups().hasPendingRequest(me, group.getId())) {
                buttons.add(FlatButton.neutral("Cancel request",
                        e -> act.accept(() -> ctx.groups().cancelJoinRequest(me, group.getId()))));
            } else {
                buttons.add(FlatButton.primary("Request to join",
                        e -> act.accept(() -> ctx.groups().requestToJoin(me, group.getId()))));
            }
        } else if (role.get() != GroupRole.PRIMARY_ADMIN || group.memberCount() == 1) {
            buttons.add(FlatButton.neutral("Leave", e -> {
                if (UiSupport.confirm(parent, "Leave " + group.getName() + "?")) {
                    act.accept(() -> ctx.groups().leave(me, group.getId()));
                }
            }));
        }
        return buttons;
    }

    static String subtitle(Group group, long me) {
        String members = group.memberCount() + " member" + (group.memberCount() == 1 ? "" : "s");
        return group.roleOf(me).map(r -> r.getDisplayName() + "  ·  " + members).orElse(members);
    }
}
