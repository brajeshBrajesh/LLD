interface NotificationStrategy{
    void sendNotification(String msg); // default public
}

interface EmailNotificationStrategy extends NotificationStrategy{
 // automatically overrides sendNotification()
}

interface WebhookNotificationStrategy extends NotificationStrategy{
    // private void webhookPrerequisite(); If we make this private then we have to give declaration as well 
    void webhookPrerequisite();
}

class EmailNotifications implements EmailNotificationStrategy{
    public void sendNotification(String msg){
        System.out.println("Sending notification via Email "+ msg);
    }
}

class PagerDutyNotifications implements WebhookNotificationStrategy{
    public void sendNotification(String msg){
        webhookPrerequisite();
        System.out.println("Sending notification via Pagerduty ( Webhook ) "+ msg);
    }

    // private void  webhookPrerequisite(){ // we can never narrow down access specifier(public to private -> Not allowed)
    public void  webhookPrerequisite(){
        System.out.println("Doing webhookPrerequisite before sending notification via pagerduty");
    }
}

class SlackNotifications implements WebhookNotificationStrategy{
       public void sendNotification(String msg){
        webhookPrerequisite();
        System.out.println("Sending notification via Pagerduty ( Slack ) "+ msg);
    }

    public void  webhookPrerequisite(){
        System.out.println("Doing webhookPrerequisite before sending notification via slack");
    }
}

class NotificationService{
    NotificationStrategy notificationStrategy;

    public NotificationService(NotificationStrategy notificationStrategy){
        this.notificationStrategy = notificationStrategy;
    }

    public void setNotificationStrategy(NotificationStrategy notificationStrategy){
        this.notificationStrategy = notificationStrategy;
    }

    public void sendNotification(String msg){
        notificationStrategy.sendNotification(msg);
    }
}

public class Strategy{
    public static void main(String [] args){
        NotificationStrategy emailNotifications = new EmailNotifications();
        NotificationStrategy pagerDutyNotifications = new PagerDutyNotifications();
        NotificationStrategy slackNotifications = new SlackNotifications();

        NotificationService notificationService = new NotificationService(emailNotifications);

        notificationService.sendNotification("Sample message");

        notificationService.setNotificationStrategy(pagerDutyNotifications);
        notificationService.sendNotification("Sample message");

        notificationService.setNotificationStrategy(slackNotifications);
        notificationService.sendNotification("Sample message");


    }
}