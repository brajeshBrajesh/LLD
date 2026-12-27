interface Notification {
    void send(String msg);
}

class AwsEmailNotification implements Notification {
    public void send(String msg) {
        System.out.println("Sending email using AWS SES: " + msg);
    }
}

class AwsWebhookNotification implements Notification {
    public void send(String msg) {
        System.out.println("Sending webhook using AWS: " + msg);
    }
}

class AzureEmailNotification implements Notification {
    public void send(String msg) {
        System.out.println("Sending email using Azure: " + msg);
    }
}

class AzureWebhookNotification implements Notification {
    public void send(String msg) {
        System.out.println("Sending webhook using Azure: " + msg);
    }
}
class NotificationFactory {

    public Notification getNotification(String provider, String type) {

        if (provider.equalsIgnoreCase("AWS")) {

            if (type.equalsIgnoreCase("email")) {
                return new AwsEmailNotification();
            } else {
                return new AwsWebhookNotification();
            }

        } else if (provider.equalsIgnoreCase("AZURE")) {

            if (type.equalsIgnoreCase("email")) {
                return new AzureEmailNotification();
            } else {
                return new AzureWebhookNotification();
            }
        }

        throw new IllegalArgumentException("Invalid provider");
    }
}

public class AbstractFactoryWrong{
    public static void main(String [] args){
        
    }
}