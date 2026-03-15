package creational.factory.registery;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import creational.factory.interfaces.Notification;
import creational.factory.model.NotificationType;

public class NotificationRegistry {

    private final Map<NotificationType, Notification> registry = new ConcurrentHashMap<>();

    public void register(NotificationType type, Notification notification) {
        registry.put(type, notification);
    }

    public Notification get(NotificationType type) {
        return registry.get(type);
    }
}