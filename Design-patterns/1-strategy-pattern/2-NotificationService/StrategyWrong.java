// Scenario: Sumo Logic Notification System

// Your application evaluates monitors and sends notifications when conditions are met.

// There are two notification types:
// 1. Email: Uses AWS SES.
// 2. Webhook: Supports Slack, PagerDuty, SIEM, etc.


class NotificationService {

    public void sendNotification(String type, String message) {

        if (type.equals("EMAIL")) {
            System.out.println("Sending Email via AWS SES: " + message);

        } else if (type.equals("SLACK")) {
            System.out.println("Sending Slack notification: " + message);

        } else if (type.equals("PAGERDUTY")) {
            System.out.println("Sending PagerDuty notification: " + message);

        } else if (type.equals("SIEM")) {
            System.out.println("Sending SIEM notification: " + message);

        } else {
            throw new IllegalArgumentException("Invalid notification type");
        }
    }
}

public class StrategyWrong{
    public static void main(String [] args){
        NotificationService notificationService = new NotificationService();
        notificationService.sendNotification("EMAIL","Notification");
    }
}