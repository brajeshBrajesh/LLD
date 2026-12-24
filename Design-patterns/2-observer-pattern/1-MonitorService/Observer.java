
import java.util.*;
interface NotificationStrategy{
    void sendNotification(String msg);
}

interface EmailNotificationStrategy extends NotificationStrategy {

}

interface WebhookNotificationStrategy extends NotificationStrategy{

}

class EmailNotifications implements EmailNotificationStrategy{
    public void  sendNotification(String msg){
        System.out.println("Send email notification " + msg);
    }
}

class PagerDutyNotifications implements WebhookNotificationStrategy{
        public void  sendNotification(String msg){
        System.out.println("Send pagerduty notification " + msg);
    }
}


class Monitor{
    private List<NotificationStrategy> notificationSubscribers = new ArrayList<>();
    
    public Monitor(List<NotificationStrategy> notificationSubscribers){
    
        this.notificationSubscribers = new ArrayList<>( notificationSubscribers);
    
    }
    public void evaluateConditionAndSend(int a,int b){
        if(a == b){
            for(NotificationStrategy ns : notificationSubscribers){
                try{
                    ns.sendNotification("Message");}
                catch( Exception e){
                    System.out.println("Failed" + e.getMessage());
                }
                            
                }
        }
    }
    public void subscribeToNotifications(NotificationStrategy notificationStrategy){
        notificationSubscribers.add(notificationStrategy);
    }

    public void unsubscribeToNotifications(NotificationStrategy notificationStrategy)
    {
        notificationSubscribers.remove(notificationStrategy);
    }
}

public class Observer{
    public static void main(String [] args){
        NotificationStrategy emailNotificationStrategy = new EmailNotifications();
        NotificationStrategy pagerdutyNotificationStrategy  = new PagerDutyNotifications();
        Monitor monitor = new Monitor(
            new ArrayList<>(
                Arrays.asList(emailNotificationStrategy,pagerdutyNotificationStrategy)
                )
            );
        monitor.evaluateConditionAndSend(1,1);
        monitor.unsubscribeToNotifications(pagerdutyNotificationStrategy);
        monitor.evaluateConditionAndSend(1,1);
    }
}
