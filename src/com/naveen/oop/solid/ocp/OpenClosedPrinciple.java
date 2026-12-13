package com.naveen.oop.solid.ocp;

/**
 * <b>O - Open/Closed Principle.</b>
 *
 * <p>Software should be <i>open for extension</i> (we can add new behaviour) but
 * <i>closed for modification</i> (we do not edit existing, tested code to do it).
 * {@code NotificationService} depends only on the {@code Notification} interface, so
 * adding WhatsApp (or push, Slack, ...) means adding a new class, not changing the service.
 */
public class OpenClosedPrinciple {

    interface Notification {
        void send(String message);
    }

    static class EmailNotification implements Notification {
        @Override
        public void send(String message) {
            System.out.println("send email: " + message);
        }
    }

    static class SmsNotification implements Notification {
        @Override
        public void send(String message) {
            System.out.println("send SMS: " + message);
        }
    }

    /** Added later without modifying NotificationService. */
    static class WhatsappNotification implements Notification {
        @Override
        public void send(String message) {
            System.out.println("send WhatsApp: " + message);
        }
    }

    static class NotificationService {
        void notifyUser(Notification channel, String message) {
            channel.send(message);
        }
    }

    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.notifyUser(new EmailNotification(), "your order has shipped");
        service.notifyUser(new SmsNotification(), "your OTP is ready");
        service.notifyUser(new WhatsappNotification(), "delivery timing updated");
    }
}
