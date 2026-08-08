package creational;

public class Factory {
    // Product interface
    interface Notification {
        void notifyUser();
    }

    static class EmailNotification implements Notification {
        public void notifyUser() {
            System.out.println("Sending an Email notification");
        }
    }

    static class SMSNotification implements Notification {
        public void notifyUser() {
            System.out.println("Sending an SMS notification");
        }
    }

    static class PushNotification implements Notification {
        public void notifyUser() {
            System.out.println("Sending a Push notification");
        }
    }

    // Factory
    class NotificationFactory {
        public static Notification createNotification(String type) {
            return switch (type.toLowerCase()) {
                case "email" -> new EmailNotification();
                case "sms" -> new SMSNotification();
                case "push" -> new PushNotification();

                default -> throw new IllegalArgumentException("Unknown type: " + type);
            };
        }
    }


    public static void main(String[] args) {
        Notification n1 = NotificationFactory.createNotification("email");
        Notification n2 = NotificationFactory.createNotification("sms");

        n1.notifyUser();
        n2.notifyUser();
    }
}
