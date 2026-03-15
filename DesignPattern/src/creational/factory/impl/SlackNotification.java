package creational.factory.impl;

import creational.factory.interfaces.Notification;

public class SlackNotification implements Notification {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending slack message to channel: " + recipient);
        System.out.println("Push Message: " + message);
    }
}
