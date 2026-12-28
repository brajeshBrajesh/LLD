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

interface Responsibility{
    void handler(Alert alert,AlertHandler alertHandler);

}
class ValidationHandler implements Responsibility{
    @Override
    public void handler(Alert alert,AlertHandler alertHandler){
        System.out.println("Doing validation of "+ alert);
        alertHandler.setnextResponsibility(new DedupHandler());

    }

    
}
class DedupHandler implements Responsibility{

    @Override
    public void handler(Alert alert,AlertHandler alertHandler){
        System.out.println("Doing Dedublication of "+ alert);
        alertHandler.setnextResponsibility(new SecurityHandler());

    }
    
}
class SecurityHandler implements Responsibility{

    @Override
    public void handler(Alert alert,AlertHandler alertHandler){
        System.out.println("Doing Security of "+ alert);
        alertHandler.setnextResponsibility(new NotificationHandler());

    }
    
}
class NotificationHandler implements Responsibility{

    @Override
    public void handler(Alert alert,AlertHandler alertHandler){
        System.out.println("Doing Notification of "+ alert);
        alertHandler.reset();

    }
    
}

class AlertHandler{
    Responsibility nextResponsibility;

    public AlertHandler(){
        this.nextResponsibility = new ValidationHandler();
    }
    public void setnextResponsibility(Responsibility nextResponsibility){
        this.nextResponsibility = nextResponsibility;
    }

    public void handler(Alert alert,AlertHandler alertHandler){
        nextResponsibility.handler(alert,alertHandler);
    }
    public void reset(){
        this.nextResponsibility = null;
        System.out.println("All done.Resetting");
    }
}

public class CORWrong2{
    public static void main(String [] args){
         Alert alert = new Alert(
            "ALERT-101",
            "CPU usage exceeded 90%",
            "HIGH"
        );
        AlertHandler alertHandler = new AlertHandler();
        alertHandler.handler(alert,alertHandler);
        alertHandler.handler(alert,alertHandler);
    alertHandler.handler(alert,alertHandler);
        alertHandler.handler(alert,alertHandler);
    }
}