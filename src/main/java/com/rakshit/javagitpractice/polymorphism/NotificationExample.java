package com.rakshit.javagitpractice.polymorphism;

public class NotificationExample {
    public static void main(String[] args) {
        Notification n1 = new EmailNotification();
        Notification n2 = new SMSNotification();
        Notification n3 = new WhatsAppNotification();
        n1.sendNotification();
        n2.sendNotification();
        n3.sendNotification();
    }
}
class Notification {
    void sendNotification() {
        System.out.println("Sending notification...");
    }
}
class EmailNotification extends Notification {
    @Override
    void sendNotification() {
        System.out.println("Sending notification through Email");
    }
}
class SMSNotification extends Notification {
    @Override
    void sendNotification() {
        System.out.println("Sending notification through SMS");
    }
}
class WhatsAppNotification extends Notification {
    @Override
    void sendNotification() {
        System.out.println("Sending notification through WhatsApp");
    }
}
