package connecthub.ui.components;

import connecthub.ui.Theme;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;

/** Flat underlined tabs, matching the rest of the UI better than the default tabbed pane. */
public class Tabs extends JPanel {

    private final JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final List<JButton> buttons = new ArrayList<>();
    private int selected = -1;

    public Tabs() {
        super(new BorderLayout(0, 10));
        setOpaque(false);
        bar.setOpaque(false);
        bar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER));
        content.setOpaque(false);
        add(bar, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
    }

    public void addTab(String title, JComponent component) {
        int index = buttons.size();
        JButton button = new JButton(title);
        button.setFont(Theme.BOLD);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> setSelectedIndex(index));
        buttons.add(button);
        bar.add(button);
        content.add(component, String.valueOf(index));
        if (selected < 0) setSelectedIndex(0);
        else style(button, false);
    }

    public void setTitleAt(int index, String title) {
        buttons.get(index).setText(title);
    }

    public int getSelectedIndex() {
        return selected;
    }

    public int getTabCount() {
        return buttons.size();
    }

    public void setSelectedIndex(int index) {
        if (index < 0 || index >= buttons.size()) return;
        selected = index;
        for (int i = 0; i < buttons.size(); i++) style(buttons.get(i), i == index);
        cards.show(content, String.valueOf(index));
    }

    @Override
    public void removeAll() {
        buttons.clear();
        bar.removeAll();
        content.removeAll();
        selected = -1;
        revalidate();
        repaint();
    }

    private static void style(JButton b, boolean active) {
        b.setForeground(active ? Theme.PRIMARY : Theme.MUTED);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, active ? Theme.PRIMARY : new java.awt.Color(0, 0, 0, 0)),
                BorderFactory.createEmptyBorder(6, 14, 6, 14)));
    }
}
