package org.example.adapters.notification;


import org.example.ports.notification.NotificationSender;

public class ConsoleNotificationSender implements NotificationSender {
    @Override
    public void send(String to, String subject, String body) {
        System.out.println("[NOTIFY] to=" + to + " subj=" + subject + "\n" + body);
    }
}
