package creational.factory.service;

import creational.factory.interfaces.Notification;
import creational.factory.interfaces.NotificationFactory;
import creational.factory.model.NotificationType;

public class NotificationService {

    private final NotificationFactory factory;

    public NotificationService(NotificationFactory factory) {
        this.factory = factory;
    }

    public void sendNotification(
            NotificationType type,
            String recipient,
            String message) {

        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient cannot be empty");
        }

        Notification notification = factory.createNotification(type);
        notification.send(recipient, message);
    }
}