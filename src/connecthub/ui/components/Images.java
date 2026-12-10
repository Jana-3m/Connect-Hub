package connecthub.ui.components;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/** Loads and scales images from disk, with a small cache. */
public final class Images {

    private static final int MAX_CACHE = 64;
    private static final Map<String, BufferedImage> CACHE = new LinkedHashMap<>(16, 0.75f, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<String, BufferedImage> eldest) {
            return size() > MAX_CACHE;
        }
    };

    private Images() {
    }

    /** Returns the image or null when the file is missing or unreadable. */
    public static BufferedImage load(File file) {
        if (file == null) return null;
        String key = file.getAbsolutePath() + "@" + file.lastModified();
        synchronized (CACHE) {
            if (CACHE.containsKey(key)) return CACHE.get(key);
        }
        BufferedImage img;
        try {
            img = ImageIO.read(file);
        } catch (IOException e) {
            img = null;
        }
        synchronized (CACHE) {
            CACHE.put(key, img);
        }
        return img;
    }

    /** Scales so the image fits in maxWidth x maxHeight, keeping its aspect ratio. */
    public static Image fit(BufferedImage img, int maxWidth, int maxHeight) {
        double scale = Math.min(1.0, Math.min((double) maxWidth / img.getWidth(), (double) maxHeight / img.getHeight()));
        return resize(img, (int) Math.max(1, img.getWidth() * scale), (int) Math.max(1, img.getHeight() * scale));
    }

    /** Scales and crops so the image fully covers width x height. */
    public static BufferedImage cover(BufferedImage img, int width, int height) {
        double scale = Math.max((double) width / img.getWidth(), (double) height / img.getHeight());
        int w = (int) Math.ceil(img.getWidth() * scale);
        int h = (int) Math.ceil(img.getHeight() * scale);
        BufferedImage out = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = out.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(img, (width - w) / 2, (height - h) / 2, w, h, null);
        g.dispose();
        return out;
    }

    private static BufferedImage resize(BufferedImage img, int w, int h) {
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = out.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(img, 0, 0, w, h, null);
        g.dispose();
        return out;
    }
}
