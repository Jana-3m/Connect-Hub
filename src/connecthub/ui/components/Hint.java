package connecthub.ui.components;

import connecthub.ui.Theme;

import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.text.JTextComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;

/** Text inputs that show grey hint text while empty. */
public final class Hint {

    private Hint() {
    }

    public static JTextField field(String hint) {
        return Theme.styled(new JTextField() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                paintHint(g, this, hint);
            }
        });
    }

    public static JPasswordField password(String hint) {
        return Theme.styled(new JPasswordField() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                paintHint(g, this, hint);
            }
        });
    }

    public static JTextArea area(String hint, int rows) {
        JTextArea area = new JTextArea(rows, 20) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                paintHint(g, this, hint);
            }
        };
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return Theme.styled(area);
    }

    private static void paintHint(Graphics g, JTextComponent field, String hint) {
        if (field.getDocument().getLength() > 0) return;
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(Theme.MUTED);
        g2.setFont(field.getFont());
        Insets in = field.getInsets();
        g2.drawString(hint, in.left + 1, in.top + g2.getFontMetrics().getAscent());
        g2.dispose();
    }
}
