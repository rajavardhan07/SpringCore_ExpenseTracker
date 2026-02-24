package org.example;

public class EmailService implements  NotificationService{
    @Override
    public void notify(String msg) {
        System.out.println("Email notification sent: " + msg);
    }
}
