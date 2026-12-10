package connecthub.ui.views;

import connecthub.AppContext;
import connecthub.service.Relationship;
import connecthub.ui.UiSupport;
import connecthub.ui.components.FlatButton;

import javax.swing.JComponent;
import java.awt.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Builds the buttons that fit the relationship with another user, so the
 * profile, search and friends screens all offer the same actions.
 */
final class UserActions {

    private UserActions() {
    }

    static List<JComponent> forUser(AppContext ctx, Component parent, long me, long other,
                                    Consumer<Runnable> act) {
        List<JComponent> buttons = new ArrayList<>();
        Relationship rel = ctx.friends().relationship(me, other);
        switch (rel) {
            case NONE -> buttons.add(FlatButton.primary("Add friend",
                    e -> act.accept(() -> ctx.friends().sendRequest(me, other))));
            case REQUEST_SENT -> buttons.add(FlatButton.neutral("Cancel request",
                    e -> act.accept(() -> ctx.friends().cancelRequest(me, other))));
            case REQUEST_RECEIVED -> {
                buttons.add(FlatButton.primary("Accept",
                        e -> act.accept(() -> ctx.friends().acceptRequest(me, other))));
                buttons.add(FlatButton.neutral("Decline",
                        e -> act.accept(() -> ctx.friends().declineRequest(me, other))));
            }
            case FRIENDS -> buttons.add(FlatButton.neutral("Unfriend", e -> {
                if (UiSupport.confirm(parent, "Remove " + ctx.users().nameOf(other) + " from your friends?")) {
                    act.accept(() -> ctx.friends().removeFriend(me, other));
                }
            }));
            case BLOCKED -> buttons.add(FlatButton.neutral("Unblock",
                    e -> act.accept(() -> ctx.friends().unblock(me, other))));
            case SELF, BLOCKED_BY -> {
                return buttons;
            }
        }
        if (rel != Relationship.BLOCKED) {
            buttons.add(FlatButton.danger("Block", e -> {
                if (UiSupport.confirm(parent, "Block " + ctx.users().nameOf(other)
                        + "? You will be unfriended and won't see each other.")) {
                    act.accept(() -> ctx.friends().block(me, other));
                }
            }));
        }
        return buttons;
    }

    static String label(Relationship rel) {
        return switch (rel) {
            case FRIENDS -> "Friends";
            case REQUEST_SENT -> "Request sent";
            case REQUEST_RECEIVED -> "Sent you a request";
            case BLOCKED -> "Blocked";
            default -> "";
        };
    }
}
