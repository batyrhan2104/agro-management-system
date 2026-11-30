
package com.agro.service;

public class EmailNotificationService
        implements NotificationService {

    @Override
    public void sendNotification(String message) {

        System.out.println("Sending email...");
        System.out.println("Message: " + message);
        System.out.println("Email sent successfully!");

    }
}
