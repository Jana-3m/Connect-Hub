package connecthub.ui;

import connecthub.service.ServiceException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Component;
import java.awt.FlowLayout;
import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Shared UI helpers: running actions with error dialogs, file choosers, formatting. */
public final class UiSupport {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("d MMM yyyy");
    private static File lastDirectory;

    private UiSupport() {
    }

    /**
     * Runs a user action. Business errors are shown as a friendly message;
     * {@code onSuccess} runs only if the action completed.
     */
    public static void run(Component parent, Runnable action, Runnable onSuccess) {
        try {
            action.run();
            if (onSuccess != null) onSuccess.run();
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(parent, e.getMessage(), "Connect Hub", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(parent, "Something went wrong: " + e.getMessage(),
                    "Connect Hub", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static boolean confirm(Component parent, String message) {
        return JOptionPane.showConfirmDialog(parent, message, "Please confirm",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    public static void info(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Connect Hub", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Lets the user pick an image file; returns null if cancelled. */
    public static File chooseImage(Component parent) {
        JFileChooser chooser = new JFileChooser(lastDirectory);
        chooser.setFileFilter(new FileNameExtensionFilter("Images (png, jpg, gif, bmp)", "png", "jpg", "jpeg", "gif", "bmp"));
        chooser.setAcceptAllFileFilterUsed(false);
        if (chooser.showOpenDialog(parent) != JFileChooser.APPROVE_OPTION) return null;
        lastDirectory = chooser.getCurrentDirectory();
        return chooser.getSelectedFile();
    }

    public static String timeAgo(LocalDateTime time) {
        if (time == null) return "";
        Duration d = Duration.between(time, LocalDateTime.now());
        if (d.toMinutes() < 1) return "just now";
        if (d.toHours() < 1) return d.toMinutes() + " min ago";
        if (d.toDays() < 1) return d.toHours() + " h ago";
        if (d.toDays() < 7) return d.toDays() + " d ago";
        return time.format(DATE);
    }

    /** A transparent left-aligned row of components. */
    public static JPanel row(Component... components) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        row.setOpaque(false);
        for (Component c : components) row.add(c);
        return row;
    }
}
