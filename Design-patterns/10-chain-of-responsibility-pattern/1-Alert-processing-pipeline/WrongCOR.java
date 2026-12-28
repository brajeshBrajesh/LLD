
class Alert {
    String alertId;
    String message;
    String severity;

    public Alert(String alertId, String message, String severity) {
        this.alertId = alertId;
        this.message = message;
        this.severity = severity;
    }
}

class AlertProcessor {

    public void processAlert(Alert alert) {

        // Step 1: Validation
        if (alert.alertId == null || alert.message == null) {
            System.out.println("Invalid alert");
            return;
        }

        // Step 2: Deduplication
        if (alert.alertId.equals("DUPLICATE")) {
            System.out.println("Duplicate alert. Ignoring.");
            return;
        }

        // Step 3: Severity Check
        if (!alert.severity.equals("HIGH") &&
            !alert.severity.equals("CRITICAL")) {
            System.out.println("Alert severity too low. Ignoring.");
            return;
        }

        // Step 4: Notification
        System.out.println("Sending notification for alert: "
                           + alert.alertId);
    }
}

public class WrongCOR {
    public static void main(String[] args) {

        Alert alert = new Alert(
            "ALERT-101",
            "CPU usage exceeded 90%",
            "HIGH"
        );

        AlertProcessor processor = new AlertProcessor();
        processor.processAlert(alert);
    }
}
