package connecthub.ui.components;

import connecthub.ui.Theme;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;

/** A flat rounded button with a few predefined styles. */
public class FlatButton extends JButton {

    public enum Style {
        PRIMARY(Theme.PRIMARY, Theme.PRIMARY_HOVER, Color.WHITE),
        SECONDARY(Theme.PRIMARY_SOFT, new Color(0xDCE3FA), Theme.PRIMARY),
        NEUTRAL(new Color(0xEEF0F3), new Color(0xE2E5E9), Theme.TEXT),
        DANGER(new Color(0xFDECEC), new Color(0xFAD9D9), Theme.DANGER);

        private final Color background;
        private final Color hover;
        private final Color foreground;

        Style(Color background, Color hover, Color foreground) {
            this.background = background;
            this.hover = hover;
            this.foreground = foreground;
        }
    }

    private final Style style;

    public FlatButton(String text, Style style) {
        super(text);
        this.style = style;
        setForeground(style.foreground);
        setFont(Theme.BOLD);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setRolloverEnabled(true);
    }

    public FlatButton(String text, Style style, ActionListener action) {
        this(text, style);
        addActionListener(action);
    }

    public static FlatButton primary(String text, ActionListener action) {
        return new FlatButton(text, Style.PRIMARY, action);
    }

    public static FlatButton secondary(String text, ActionListener action) {
        return new FlatButton(text, Style.SECONDARY, action);
    }

    public static FlatButton neutral(String text, ActionListener action) {
        return new FlatButton(text, Style.NEUTRAL, action);
    }

    public static FlatButton danger(String text, ActionListener action) {
        return new FlatButton(text, Style.DANGER, action);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color fill = getModel().isRollover() || getModel().isPressed() ? style.hover : style.background;
        if (!isEnabled()) {
            fill = new Color(fill.getRed(), fill.getGreen(), fill.getBlue(), 110);
        }
        g2.setColor(fill);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
        g2.dispose();
        super.paintComponent(g);
    }
}
