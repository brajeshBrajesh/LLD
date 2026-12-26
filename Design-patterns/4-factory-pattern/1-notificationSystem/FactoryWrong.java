
interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    public void send(String message) {
        System.out.println("Sending Email using AWS SES: " + message);
    }
}

class WebhookNotification implements Notification {
    public void send(String message) {
        System.out.println("Sending Webhook notification: " + message);
    }
}

class NotificationService {

    public void sendNotification(String type, String message) {

        Notification notification;

        if (type.equalsIgnoreCase("EMAIL")) {
            notification = new EmailNotification();
        } 
        else if (type.equalsIgnoreCase("WEBHOOK")) {
            notification = new WebhookNotification();
        } 
        else {
            throw new IllegalArgumentException("Invalid notification type");
        }

        notification.send(message);
    }
}

public class FactoryWrong {
    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.sendNotification("EMAIL", "Server is down!");
        service.sendNotification("WEBHOOK", "CPU usage is high!");
    }
}
