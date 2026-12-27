interface Notification{
    void send(String msg);
}

interface EmailNotificationInt extends Notification{

}
interface WebhookNotificationInt extends Notification{
    default void webhookCentricMethod(){
          System.out.println("webhookCentricMethod ");
    }
}

class EmailNotification implements EmailNotificationInt{
    public void send(String msg){
        System.out.println("Sending email notifications "+ msg);
    }
}

class PagerdutyNotification implements WebhookNotificationInt{
    public void send(String msg){

        System.out.println("Sending pagerduty notification "+msg);
    }
    
}

class SlackNotification implements WebhookNotificationInt{
    public void send(String msg){
         System.out.println("Sending SlackNotification notification "+msg);
    }

}


interface NotificationFactoryMethod{
    Notification createNotification();
}

class EmailNotificationFactoryMethod implements NotificationFactoryMethod{
    public Notification createNotification(){
        return new EmailNotification();
    }
}


class PagerdutyNotificationFactoryMethod implements NotificationFactoryMethod{
    public Notification createNotification(){
        return new PagerdutyNotification();
    }
}

class SlackNotificationFactoryMethod implements NotificationFactoryMethod{
    public Notification createNotification(){
        return new SlackNotification();
    }
}




class NotificationService {


    public void  sendNotification(NotificationFactoryMethod notificationFactoryMethod, String msg){
        Notification notificationType = notificationFactoryMethod.createNotification();
        notificationType.send(msg);
    }

}

public class FactoryMethod{
    public static void main(String [] args){

        NotificationService notificationService = new NotificationService();

        NotificationFactoryMethod emailNotificationFactoryMethod = new EmailNotificationFactoryMethod();
        NotificationFactoryMethod pagerdutyNotificationFactoryMethod = new PagerdutyNotificationFactoryMethod();
        NotificationFactoryMethod slackNotificationFactoryMethod = new SlackNotificationFactoryMethod();
        

        notificationService.sendNotification(emailNotificationFactoryMethod ,"Notification msg");
        notificationService.sendNotification(slackNotificationFactoryMethod,"Notification msg");

    }
}