package connecthub.service;

import connecthub.event.DomainEvent;
import connecthub.event.EventBus;
import connecthub.model.Notification;
import connecthub.persistence.Repository;

import java.util.Comparator;
import java.util.List;

/**
 * Listens to every domain event and stores the resulting notifications.
 * Other services never call this class directly; they only publish events.
 */
public class NotificationService {

    private final Repository<Notification> notifications;

    public NotificationService(Repository<Notification> notifications, NotificationFactory factory, EventBus events) {
        this.notifications = notifications;
        events.subscribe(DomainEvent.class, event -> factory.create(event).forEach(notifications::save));
    }

    public List<Notification> forUser(long userId) {
        return notifications.findWhere(n -> n.getRecipientId() == userId).stream()
                .sorted(Comparator.comparing(Notification::getCreatedAt).reversed())
                .toList();
    }

    public long unreadCount(long userId) {
        return notifications.findWhere(n -> n.getRecipientId() == userId && !n.isRead()).size();
    }

    public void markRead(long userId, long notificationId) {
        notifications.findById(notificationId)
                .filter(n -> n.getRecipientId() == userId && !n.isRead())
                .ifPresent(n -> {
                    n.markRead();
                    notifications.save(n);
                });
    }

    public void markAllRead(long userId) {
        forUser(userId).stream().filter(n -> !n.isRead()).forEach(n -> {
            n.markRead();
            notifications.save(n);
        });
    }

    public void clear(long userId) {
        notifications.deleteWhere(n -> n.getRecipientId() == userId);
    }
}
