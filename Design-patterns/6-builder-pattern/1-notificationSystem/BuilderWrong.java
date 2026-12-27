/* Problem: Notification Configuration
Suppose our monitoring system sends notifications through Email or Webhook.

A notification configuration has several properties:
- type - EMAIL / WEBHOOK (mandatory)
- recipient - email address or webhook URL (mandatory)
- subject - optional
- message - mandatory
- retryCount - optional, default 3
- priority - optional, default MEDIUM
- enableLogging - optional, default true */


class Notification {

    private String type;
    private String recipient;
    private String subject;
    private String message;
    private int retryCount;
    private String priority;
    private boolean enableLogging;

    public Notification(
            String type,
            String recipient,
            String subject,
            String message,
            int retryCount,
            String priority,
            boolean enableLogging) {

        this.type = type;
        this.recipient = recipient;
        this.subject = subject;
        this.message = message;
        this.retryCount = retryCount;
        this.priority = priority;
        this.enableLogging = enableLogging;
    }

    public void send() {
        System.out.println("Sending " + type + " notification");
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

public class BuilderWrong {

    public static void main(String[] args) {

        Notification email = new Notification(
                "EMAIL",
                "user@gmail.com",
                "Server Down",
                "Production server is down",
                5,
                "HIGH",
                true
        );

        Notification webhook = new Notification(
                "WEBHOOK",
                "https://example.com/webhook",
                null,
                "CPU utilization exceeded 90%",
                3,
                "MEDIUM",
                false
        );

        email.send();
         System.out.println("---------------------------");
        webhook.send();
    }
}
