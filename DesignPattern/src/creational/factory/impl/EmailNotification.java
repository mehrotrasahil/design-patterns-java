package creational.factory.impl;

import creational.factory.interfaces.Notification;

public class EmailNotification implements Notification {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending EMAIL to " + recipient);
        System.out.println("Email Message: " + message);
    }

}
