package creational.factory.factory;

import creational.factory.interfaces.Notification;
import creational.factory.interfaces.NotificationFactory;
import creational.factory.model.NotificationType;
import creational.factory.registery.NotificationRegistry;

public class DefaultNotificationFactory implements NotificationFactory {

    private final NotificationRegistry registry;

    public DefaultNotificationFactory(NotificationRegistry registry) {
        this.registry = registry;
    }

    @Override
    public Notification createNotification(NotificationType type) {

        Notification notification = registry.get(type);

        if (notification == null) {
            throw new IllegalArgumentException(
                    "Unsupported notification type: " + type);
        }

        return notification;
    }
}