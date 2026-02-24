package org.example;

public class PhoneService implements NotificationService {
    @Override
    public void notify(String msg) {
        System.out.println("Phone notification: " + msg);
    }
}
