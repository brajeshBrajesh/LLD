
interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}

class WebhookNotification implements Notification {
    public void send(String message) {
        System.out.println("Sending Webhook: " + message);
    }
}

// Notification with logging
class EmailNotificationWithLogging implements Notification {
    public void send(String message) {
        System.out.println("Logging notification...");
        System.out.println("Sending Email: " + message);
    }
}

// Notification with logging and encryption
class EmailNotificationWithLoggingAndEncryption implements Notification {
    public void send(String message) {
        System.out.println("Logging notification...");
        message = "ENCRYPTED_" + message;
        System.out.println("Sending Email: " + message);
    }
}

public class WrongDecorator{
    public static void main(String [] args){
        
    }
}