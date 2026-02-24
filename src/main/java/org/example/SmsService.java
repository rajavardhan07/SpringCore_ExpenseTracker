package org.example;

public class SmsService implements NotificationService{
    @Override
    public void notify(String msg) {
        System.out.println("SMS notification sent: " + msg);
    }
}
