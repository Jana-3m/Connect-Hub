package connecthub.persistence;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.UUID;

/**
 * Copies images the user picks into the app's data folder and stores them by a
 * relative path, so saved data keeps working when the project moves to another machine.
 */
public class MediaStore {

    private static final String FOLDER = "media";
    private final Path dataDir;

    public MediaStore(Path dataDir) {
        this.dataDir = dataDir;
    }

    /** Copies the file into the media folder and returns the path to store. */
    public String importImage(File source) {
        String name = source.getName();
        int dot = name.lastIndexOf('.');
        String ext = dot >= 0 ? name.substring(dot).toLowerCase(Locale.ROOT) : ".png";
        String stored = FOLDER + "/" + UUID.randomUUID() + ext;
        try {
            Path target = dataDir.resolve(stored);
            Files.createDirectories(target.getParent());
            Files.copy(source.toPath(), target);
            return stored;
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save image " + name, e);
        }
    }

    /** Resolves a stored path to a file; returns null if it doesn't exist. */
    public File resolve(String storedPath) {
        if (storedPath == null || storedPath.isBlank()) return null;
        Path p = Path.of(storedPath);
        File file = (p.isAbsolute() ? p : dataDir.resolve(p)).toFile();
        return file.isFile() ? file : null;
    }
}
