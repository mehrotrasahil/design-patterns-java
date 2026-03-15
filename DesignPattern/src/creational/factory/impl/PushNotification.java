package creational.factory.impl;

import creational.factory.interfaces.Notification;

public class PushNotification implements Notification {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending PUSH notification to device: " + recipient);
        System.out.println("Push Message: " + message);
    }
}
