package connecthub.ui.components;

import connecthub.ui.Theme;

import javax.swing.JComponent;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * Round picture. Shows the image if there is one, otherwise the first letter
 * of the name on a colour derived from the name. Optionally shows an online dot.
 */
public class Avatar extends JComponent {

    private static final Color[] PALETTE = {
            new Color(0x5C7CFA), new Color(0x20C997), new Color(0xF59F00),
            new Color(0xE64980), new Color(0x7950F2), new Color(0x15AABF), new Color(0xFA5252)
    };

    private final int size;
    private final String name;
    private final BufferedImage image;
    private boolean online;
    private boolean showStatus;
    private Color ring;

    public Avatar(String name, File imageFile, int size) {
        this.name = name == null || name.isBlank() ? "?" : name;
        this.size = size;
        BufferedImage raw = Images.load(imageFile);
        this.image = raw == null ? null : Images.cover(raw, size, size);
        setPreferredSize(new Dimension(size, size));
        setMinimumSize(getPreferredSize());
        setMaximumSize(getPreferredSize());
        setOpaque(false);
    }

    public Avatar withStatus(boolean online) {
        this.showStatus = true;
        this.online = online;
        return this;
    }

    /** Draws a coloured ring around the picture (used for stories). */
    public Avatar withRing(Color color) {
        this.ring = color;
        return this;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        Ellipse2D circle = new Ellipse2D.Double(0, 0, size, size);
        if (image != null) {
            g2.setClip(circle);
            g2.drawImage(image, 0, 0, null);
            g2.setClip(null);
        } else {
            g2.setColor(PALETTE[Math.floorMod(name.toLowerCase().hashCode(), PALETTE.length)]);
            g2.fill(circle);
            g2.setColor(Color.WHITE);
            g2.setFont(Theme.BOLD.deriveFont(size * 0.42f));
            String letter = name.substring(0, 1).toUpperCase();
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(letter, (size - fm.stringWidth(letter)) / 2, (size - fm.getHeight()) / 2 + fm.getAscent());
        }
        if (ring != null) {
            g2.setColor(ring);
            g2.setStroke(new BasicStroke(3f));
            g2.drawOval(1, 1, size - 3, size - 3);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(3, 3, size - 7, size - 7);
        }
        if (showStatus) {
            int d = Math.max(9, size / 4);
            g2.setColor(online ? Theme.SUCCESS : new Color(0xADB5BD));
            g2.fillOval(size - d, size - d, d, d);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(size - d, size - d, d, d);
        }
        g2.dispose();
    }
}
