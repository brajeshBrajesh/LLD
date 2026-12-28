/*
This is still wrong solution.
In COR, we dont manully set states.
Rather client just starts the process and it auto comletes
*/
class Alert {
    String alertId;
    String message;
    String severity;

    public Alert(String alertId, String message, String severity) {
        this.alertId = alertId;
        this.message = message;
        this.severity = severity;
    }

    @Override
    public String toString(){
        return this.alertId + " " + this.message + " " + this.severity;
    }
}

abstract class Responsibility{
    Responsibility nextResponsibility;
    public void setNextResponsibility(Responsibility nextResponsibility){
        this.nextResponsibility = nextResponsibility;
    }
    public abstract void handler(Alert alert);
}
class ValidationHandler extends Responsibility{
    @Override
    public void handler(Alert alert){
        System.out.println("Doing validation of "+ alert);
        nextResponsibility.handler(alert);
    }

    
}
class DedupHandler extends Responsibility{

    @Override
    public void handler(Alert alert){
        System.out.println("Doing Dedublication of "+ alert);
        nextResponsibility.handler(alert);

    }
    
}
class SecurityHandler extends Responsibility{

    @Override
    public void handler(Alert alert){
        System.out.println("Doing Security of "+ alert);
        nextResponsibility.handler(alert);

    }
    
}
class NotificationHandler extends Responsibility{

    @Override
    public void handler(Alert alert){
        System.out.println("Doing Notification of "+ alert);
        setNextResponsibility(null);


    }
    
}

class AlertHandler{
    Responsibility responsibility;

    public AlertHandler(Responsibility responsibility){
        this.responsibility = responsibility;
    }


    public void handler(Alert alert){
        responsibility.handler(alert);
    }
   
}

public class COR{
    public static void main(String [] args){
         Alert alert = new Alert(
            "ALERT-101",
            "CPU usage exceeded 90%",
            "HIGH"
        );
        ValidationHandler validationHandler = new ValidationHandler();
        DedupHandler dedupHandler = new DedupHandler();
        SecurityHandler securityHandler = new SecurityHandler();
        NotificationHandler notificationHandler = new NotificationHandler();

        validationHandler.setNextResponsibility(dedupHandler);
        dedupHandler.setNextResponsibility(securityHandler);
        securityHandler.setNextResponsibility(notificationHandler);
        notificationHandler.setNextResponsibility(null);


        AlertHandler alertHandler = new AlertHandler(validationHandler);


        alertHandler.handler(alert);
       
    }
}