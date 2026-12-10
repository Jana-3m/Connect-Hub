package connecthub;

import connecthub.ui.LoginFrame;
import connecthub.ui.Theme;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.nio.file.Path;

/** Application entry point. Data is stored in the {@code data} folder next to where the app runs. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        Path dataDir = Path.of(args.length > 0 ? args[0] : "data");
        AppContext ctx = AppContext.create(dataDir);
        ctx.content().purgeExpiredStories();
        Runtime.getRuntime().addShutdownHook(new Thread(() -> ctx.auth().logout()));

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ignored) {
                // default look and feel is fine
            }
            Theme.install();
            new LoginFrame(ctx).setVisible(true);
        });
    }
}
