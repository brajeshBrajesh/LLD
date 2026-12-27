interface Notification{
    void send(String msg);
}

class EmailNotification implements Notification{
    public void send(String msg){
        System.out.println("Sending email notification "+msg);
    }
}

class ThirdPartySmsNotification{
    public void sendSMS(String msg){
        System.out.println("Sending notification via 3rd party " + msg );
    }
}

class AdapterService implements Notification{
    ThirdPartySmsNotification thirdPartySmsNotification;
    public AdapterService(ThirdPartySmsNotification thirdPartySmsNotification){
        this.thirdPartySmsNotification = thirdPartySmsNotification;
    }

    @Override
    public void send(String msg){
        thirdPartySmsNotification.sendSMS(msg);
    }
}
public class Adapter{
    public static void main(String [] args){
        Notification notification = new EmailNotification();
        notification.send("Message");

        ThirdPartySmsNotification thirdPartySmsNotification = new ThirdPartySmsNotification();
        Notification adapterService = new AdapterService(thirdPartySmsNotification);
        adapterService.send("notification");
    }
}