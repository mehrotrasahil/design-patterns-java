package creational.factory.runnable;

import creational.factory.factory.DefaultNotificationFactory;
import creational.factory.impl.*;
import creational.factory.model.NotificationType;
import creational.factory.registery.NotificationRegistry;
import creational.factory.service.NotificationService;

public class FactoryMethodDemo {

        public static void main(String[] args) {

                NotificationRegistry registry = new NotificationRegistry();

                registry.register(NotificationType.EMAIL, new EmailNotification());
                registry.register(NotificationType.SMS, new SMSNotification());
                registry.register(NotificationType.PUSH, new PushNotification());
                registry.register(NotificationType.SLACK, new SlackNotification());

                DefaultNotificationFactory factory = new DefaultNotificationFactory(registry);

                NotificationService service = new NotificationService(factory);

                service.sendNotification(
                                NotificationType.EMAIL,
                                "user@example.com",
                                "Your order has been shipped");

                service.sendNotification(
                                NotificationType.SMS,
                                "+919999999999",
                                "Your OTP is 4567");

                service.sendNotification(
                                NotificationType.PUSH,
                                "device123",
                                "You have a new message");

                service.sendNotification(
                                NotificationType.SLACK,
                                "#alerts",
                                "Server CPU usage high");
        }
}