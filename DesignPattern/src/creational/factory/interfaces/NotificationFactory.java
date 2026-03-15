package creational.factory.interfaces;

import creational.factory.model.NotificationType;

public interface NotificationFactory {

    Notification createNotification(NotificationType type);

}