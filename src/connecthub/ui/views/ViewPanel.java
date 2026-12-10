package connecthub.ui.views;

import connecthub.AppContext;
import connecthub.model.User;
import connecthub.ui.Navigator;
import connecthub.ui.Theme;
import connecthub.ui.UiSupport;
import connecthub.ui.components.Avatar;

import javax.swing.JPanel;
import java.awt.BorderLayout;

/**
 * Base class for the main screens. Subclasses build their widgets once and
 * implement {@link #refresh()} to reload data (Template Method).
 */
public abstract class ViewPanel extends JPanel {

    protected final AppContext ctx;
    protected final Navigator nav;

    protected ViewPanel(AppContext ctx, Navigator nav) {
        super(new BorderLayout(0, 12));
        this.ctx = ctx;
        this.nav = nav;
        setBackground(Theme.BACKGROUND);
        setBorder(Theme.padding(16));
    }

    /** Reloads the data shown on this screen. */
    public abstract void refresh();

    protected long me() {
        return ctx.auth().requireCurrentUser().getId();
    }

    protected Avatar avatarOf(long userId, int size) {
        String name = ctx.users().nameOf(userId);
        Avatar avatar = new Avatar(name, ctx.media().resolve(ctx.users().profileOf(userId).getPhotoPath()), size);
        return avatar;
    }

    protected Avatar avatarWithStatus(User user, int size) {
        return avatarOf(user.getId(), size).withStatus(user.isOnline());
    }

    /** Runs an action, then refreshes this view and the shell. */
    protected void act(Runnable action) {
        UiSupport.run(this, action, () -> {
            refresh();
            nav.refreshChrome();
        });
    }
}
