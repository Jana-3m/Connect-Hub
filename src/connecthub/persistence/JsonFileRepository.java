package connecthub.persistence;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import connecthub.model.Entity;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * A {@link Repository} kept in one JSON file. Data is cached in memory and written
 * through on every change. If another running instance of the app changes the
 * file, the cache is reloaded on the next read, so two windows stay in sync.
 */
public class JsonFileRepository<T extends Entity> implements Repository<T> {

    private final Path file;
    private final JavaType listType;
    private final ObjectMapper mapper = JsonMapper.get();

    private final Map<Long, T> cache = new LinkedHashMap<>();
    private long loadedModifiedTime = Long.MIN_VALUE;
    private long maxId;

    public JsonFileRepository(Path file, Class<T> type) {
        this.file = file;
        this.listType = mapper.getTypeFactory().constructCollectionType(List.class, type);
    }

    @Override
    public synchronized List<T> findAll() {
        refreshIfChanged();
        return new ArrayList<>(cache.values());
    }

    @Override
    public synchronized Optional<T> findById(long id) {
        refreshIfChanged();
        return Optional.ofNullable(cache.get(id));
    }

    @Override
    public synchronized List<T> findWhere(Predicate<? super T> condition) {
        refreshIfChanged();
        return cache.values().stream().filter(condition).toList();
    }

    @Override
    public synchronized T save(T entity) {
        refreshIfChanged();
        if (entity.isNew()) {
            entity.assignId(++maxId);
        } else {
            maxId = Math.max(maxId, entity.getId());
        }
        cache.put(entity.getId(), entity);
        flush();
        return entity;
    }

    @Override
    public synchronized void delete(long id) {
        refreshIfChanged();
        if (cache.remove(id) != null) {
            flush();
        }
    }

    @Override
    public synchronized int deleteWhere(Predicate<? super T> condition) {
        refreshIfChanged();
        int before = cache.size();
        cache.values().removeIf(condition);
        int removed = before - cache.size();
        if (removed > 0) {
            flush();
        }
        return removed;
    }

    private void refreshIfChanged() {
        long modified = modifiedTime();
        if (modified == loadedModifiedTime) {
            return;
        }
        cache.clear();
        if (Files.exists(file)) {
            try {
                List<T> items = mapper.readValue(file.toFile(), listType);
                for (T item : items) {
                    cache.put(item.getId(), item);
                    maxId = Math.max(maxId, item.getId());
                }
            } catch (IOException e) {
                throw new UncheckedIOException("Could not read " + file, e);
            }
        }
        loadedModifiedTime = modified;
    }

    private void flush() {
        try {
            Files.createDirectories(file.toAbsolutePath().getParent());
            Path tmp = file.resolveSibling(file.getFileName() + ".tmp");
            mapper.writerFor(listType).writeValue(tmp.toFile(), new ArrayList<>(cache.values()));
            try {
                Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING);
            }
            loadedModifiedTime = modifiedTime();
        } catch (IOException e) {
            throw new UncheckedIOException("Could not write " + file, e);
        }
    }

    private long modifiedTime() {
        try {
            return Files.exists(file) ? Files.getLastModifiedTime(file).toMillis() : -1;
        } catch (IOException e) {
            return -1;
        }
    }
}
