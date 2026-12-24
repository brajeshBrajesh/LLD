
class Monitor {

    public void evaluateCondition() {
        boolean alertTriggered = true;

        if (alertTriggered) {
            sendNotifications();
        }
    }

    private void sendNotifications() {
        EmailService emailService = new EmailService();
        SlackService slackService = new SlackService();
        PagerDutyService pagerDutyService = new PagerDutyService();

        emailService.sendEmail("Alert triggered!");
        slackService.sendSlackMessage("Alert triggered!");
        pagerDutyService.sendAlert("Alert triggered!");
    }
}

class EmailService {
    public void sendEmail(String message) {
        System.out.println("Email: " + message);
    }
}

class SlackService {
    public void sendSlackMessage(String message) {
        System.out.println("Slack: " + message);
    }
}

class PagerDutyService {
    public void sendAlert(String message) {
        System.out.println("PagerDuty: " + message);
    }
}

public class ObserverWrong{
    public static void main(String [] args){
        Monitor monitor= new Monitor();
        monitor.evaluateCondition();
    }
}
