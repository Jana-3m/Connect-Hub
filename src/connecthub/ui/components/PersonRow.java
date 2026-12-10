package connecthub.ui.components;

import connecthub.ui.Theme;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** A row with an avatar, a title, a subtitle and action buttons on the right. */
public class PersonRow extends JPanel {

    public PersonRow(Avatar avatar, String title, String subtitle, Runnable onOpen, JComponent... actions) {
        super(new BorderLayout(12, 0));
        setBackground(Theme.SURFACE);
        setBorder(Theme.cardBorder(10));

        JLabel titleLabel = Theme.label(title, Theme.BOLD, Theme.TEXT);
        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setOpaque(false);
        text.add(titleLabel);
        if (subtitle != null && !subtitle.isBlank()) {
            text.add(Theme.muted(subtitle));
        }
        text.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));

        if (onOpen != null) {
            titleLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            avatar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            MouseAdapter open = new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) { onOpen.run(); }
            };
            titleLabel.addMouseListener(open);
            avatar.addMouseListener(open);
        }

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 2));
        buttons.setOpaque(false);
        for (JComponent action : actions) buttons.add(action);

        add(avatar, BorderLayout.WEST);
        add(text, BorderLayout.CENTER);
        add(buttons, BorderLayout.EAST);
    }
}
