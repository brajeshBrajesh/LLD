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
        webhookCentricMethod();
        System.out.println("Sending pagerduty notification "+msg);
    }
    
}

class SlackNotification implements WebhookNotificationInt{
    public void send(String msg){
        webhookCentricMethod();
        System.out.println("Sending SlackNotification notification "+msg);
    }

}

class NotificationFactory{
    public Notification getNotificationType(String type){
        
            if(type.toLowerCase().equals("email")){
                return new EmailNotification();
            }
            else if (type.toLowerCase().equals( "pagerduty")){
                return new PagerdutyNotification();
            }
            else{
                return new SlackNotification();
            }
    }

}

class NotificationService {

    NotificationFactory notificationFactory;

    NotificationService(NotificationFactory notificationFactory){
        this.notificationFactory = notificationFactory;
    }
     
    public void  sendNotification(String type, String msg){
        Notification notificationType = notificationFactory.getNotificationType(type);
        notificationType.send(msg);
    }

}

public class Factory{
    public static void main(String [] args){

        NotificationFactory notificationFactory = new NotificationFactory();
        NotificationService notificationService = new NotificationService(notificationFactory);
        notificationService.sendNotification("Email","Notification msg");
        notificationService.sendNotification("slack","Notification msg");

    }
}