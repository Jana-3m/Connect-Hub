package connecthub.persistence;

import connecthub.model.Entity;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Storage abstraction used by the services. Services depend on this interface,
 * not on how or where data is stored (Dependency Inversion).
 */
public interface Repository<T extends Entity> {

    List<T> findAll();

    Optional<T> findById(long id);

    List<T> findWhere(Predicate<? super T> condition);

    default Optional<T> findFirst(Predicate<? super T> condition) {
        return findWhere(condition).stream().findFirst();
    }

    default boolean exists(Predicate<? super T> condition) {
        return findFirst(condition).isPresent();
    }

    /** Inserts a new entity (assigning its id) or updates an existing one. */
    T save(T entity);

    void delete(long id);

    /** Deletes every entity matching the condition and returns how many were removed. */
    int deleteWhere(Predicate<? super T> condition);
}
