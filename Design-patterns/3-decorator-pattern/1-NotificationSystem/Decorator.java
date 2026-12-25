interface Notification{
    void send(String msg);
}

class EmailNotification implements Notification{
    public void send(String msg){
        System.out.println("Sending email Notification " + msg );
    }
}

class SmsNotification implements Notification{
    public void send(String msg){
        System.out.println("Sending SMS notification "+msg);
    }
}
class NotificationDecorator implements Notification {
    Notification notification;

    public NotificationDecorator(Notification notification){
        this.notification = notification;
    }
    public void send(String msg){
        notification.send(msg);
    }
}
class LoggingDecorator extends NotificationDecorator {
     Notification notification;
    
    public LoggingDecorator(Notification notification){
        super(notification);
        this.notification=notification;
      
    }
    public void send(String msg){
        System.out.println("Logging the msg "+ msg);
        notification.send(msg);
    }
}

class EnctyryptionDecorator  extends NotificationDecorator {
    Notification notification;
    public EnctyryptionDecorator(Notification notification){
        super(notification);
        this.notification=notification;

    }
    public void send(String msg){
        System.out.println("Encrypting the msg "+ msg);
        notification.send(msg);
    }
}

public class Decorator{
    public static void main(String [] args){
        Notification notification = new EnctyryptionDecorator(
            new LoggingDecorator(
                new EmailNotification()
            )
        );
        notification.send("I am a message");
    }
    
}


