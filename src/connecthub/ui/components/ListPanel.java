package connecthub.ui.components;

import connecthub.ui.Theme;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.util.List;

/**
 * A vertical list of cards that stretches to the width of its scroll pane,
 * with a message shown when it is empty.
 */
public class ListPanel extends JPanel implements Scrollable {

    private final String emptyMessage;

    public ListPanel(String emptyMessage) {
        this.emptyMessage = emptyMessage;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);
    }

    public void setItems(List<? extends JComponent> items) {
        removeAll();
        if (items.isEmpty()) {
            JLabel empty = Theme.muted(emptyMessage);
            empty.setHorizontalAlignment(SwingConstants.CENTER);
            empty.setBorder(Theme.padding(24));
            add(stretch(empty));
        }
        for (JComponent item : items) {
            add(stretch(item));
            add(Box.createVerticalStrut(10));
        }
        revalidate();
        repaint();
    }

    private static JComponent stretch(JComponent c) {
        c.setAlignmentX(Component.LEFT_ALIGNMENT);
        c.setMaximumSize(new Dimension(Integer.MAX_VALUE, c.getPreferredSize().height));
        return c;
    }

    @Override
    public void doLayout() {
        // Re-measure heights after the width changes so wrapped text fits.
        for (Component c : getComponents()) {
            if (c instanceof JComponent jc && !(c instanceof Box.Filler)) {
                jc.setMaximumSize(new Dimension(Integer.MAX_VALUE, jc.getPreferredSize().height));
            }
        }
        super.doLayout();
    }

    @Override public Dimension getPreferredScrollableViewportSize() { return getPreferredSize(); }
    @Override public int getScrollableUnitIncrement(Rectangle r, int o, int d) { return 16; }
    @Override public int getScrollableBlockIncrement(Rectangle r, int o, int d) { return r.height - 32; }
    @Override public boolean getScrollableTracksViewportWidth() { return true; }
    @Override public boolean getScrollableTracksViewportHeight() { return false; }
}
