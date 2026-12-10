package connecthub.ui;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.text.DefaultCaret;
import javax.swing.border.Border;
import javax.swing.text.JTextComponent;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Font;
import java.awt.LayoutManager;

/** Colours, fonts and small factory helpers so every screen looks consistent. */
public final class Theme {

    public static final Color BACKGROUND = new Color(0xF2F4F7);
    public static final Color SURFACE = Color.WHITE;
    public static final Color BORDER = new Color(0xE3E6EA);
    public static final Color PRIMARY = new Color(0x3B5BDB);
    public static final Color PRIMARY_HOVER = new Color(0x324DBA);
    public static final Color PRIMARY_SOFT = new Color(0xE8EDFC);
    public static final Color DANGER = new Color(0xD64545);
    public static final Color SUCCESS = new Color(0x2F9E44);
    public static final Color TEXT = new Color(0x1F2329);
    public static final Color MUTED = new Color(0x6B7280);

    public static final Font BASE = new Font(Font.SANS_SERIF, Font.PLAIN, 13);
    public static final Font SMALL = BASE.deriveFont(12f);
    public static final Font BOLD = BASE.deriveFont(Font.BOLD);
    public static final Font TITLE = BASE.deriveFont(Font.BOLD, 18f);
    public static final Font HEADING = BASE.deriveFont(Font.BOLD, 15f);

    private Theme() {
    }

    public static void install() {
        UIManager.put("Label.font", BASE);
        UIManager.put("Button.font", BOLD);
        UIManager.put("TextField.font", BASE);
        UIManager.put("PasswordField.font", BASE);
        UIManager.put("TextArea.font", BASE);
        UIManager.put("TabbedPane.font", BOLD);
        UIManager.put("Spinner.font", BASE);
        UIManager.put("OptionPane.messageFont", BASE);
        UIManager.put("Panel.background", BACKGROUND);
        UIManager.put("Label.foreground", TEXT);
    }

    public static JPanel card(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(SURFACE);
        panel.setBorder(cardBorder(12));
        return panel;
    }

    public static Border cardBorder(int padding) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(padding, padding, padding, padding));
    }

    public static Border padding(int all) {
        return BorderFactory.createEmptyBorder(all, all, all, all);
    }

    public static JLabel title(String text) {
        return label(text, TITLE, TEXT);
    }

    public static JLabel heading(String text) {
        return label(text, HEADING, TEXT);
    }

    public static JLabel muted(String text) {
        return label(text, SMALL, MUTED);
    }

    public static JLabel label(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }

    public static JScrollPane scroll(JComponent content) {
        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(BACKGROUND);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getVerticalScrollBar().setUI(new SlimScrollBarUI());
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(10, 0));
        scroll.getHorizontalScrollBar().setUI(new SlimScrollBarUI());
        return scroll;
    }

    /** Wrapping, non-editable text that never scrolls its container to the caret. */
    public static JTextArea readOnlyText(String text, Font font) {
        JTextArea area = new JTextArea();
        area.setCaret(new DefaultCaret() {
            @Override protected void adjustVisibility(Rectangle r) {
                // never scroll the surrounding list to this text
            }
        });
        area.setText(text);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setOpaque(false);
        area.setFont(font);
        area.setForeground(TEXT);
        area.setBorder(BorderFactory.createEmptyBorder());
        area.setAlignmentX(Component.LEFT_ALIGNMENT);
        return area;
    }

    /** A thin rounded scrollbar without arrow buttons. */
    private static final class SlimScrollBarUI extends BasicScrollBarUI {
        @Override protected void configureScrollBarColors() {
            thumbColor = new Color(0xC5CAD3);
            trackColor = BACKGROUND;
        }
        @Override protected JButton createDecreaseButton(int o) { return zeroButton(); }
        @Override protected JButton createIncreaseButton(int o) { return zeroButton(); }
        @Override protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
            g.setColor(trackColor);
            g.fillRect(r.x, r.y, r.width, r.height);
        }
        @Override protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
            if (r.isEmpty()) return;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(thumbColor);
            g2.fillRoundRect(r.x + 2, r.y + 2, r.width - 4, r.height - 4, 8, 8);
            g2.dispose();
        }
        private static JButton zeroButton() {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(0, 0));
            return b;
        }
    }

    /** Applies the standard text field look and returns the same field. */
    public static <T extends JTextComponent> T styled(T field) {
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
        return field;
    }
}
