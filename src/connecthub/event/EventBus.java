package connecthub.event;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

/**
 * Minimal in-process publish/subscribe (Observer pattern).
 * Subscribers registered for {@link DomainEvent} itself receive every event.
 */
public class EventBus {

    private final Map<Class<?>, List<Consumer<Object>>> subscribers = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public <E extends DomainEvent> void subscribe(Class<E> type, Consumer<? super E> listener) {
        subscribers.computeIfAbsent(type, k -> new CopyOnWriteArrayList<>())
                .add(event -> listener.accept((E) event));
    }

    public void publish(DomainEvent event) {
        notify(event.getClass(), event);
        notify(DomainEvent.class, event);
    }

    private void notify(Class<?> key, DomainEvent event) {
        List<Consumer<Object>> list = subscribers.get(key);
        if (list != null) {
            list.forEach(listener -> listener.accept(event));
        }
    }
}
