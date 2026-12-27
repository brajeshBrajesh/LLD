/* Refactor BuilderWrong code using the Builder Design Pattern.

Requirements:
1. Create a static nested Builder class inside Notification.
2. Mandatory fields: type, recipient, message.
3. Optional fields should have default values.
4. Use method chaining.
5. Validate mandatory fields before creating the object.
6. Make the Notification constructor private so objects can only be created through the Builder. */


class Notification {

    private final String type;
    private final String recipient;
    private final String subject;
    private final String message;
    private final int retryCount;
    private final String priority;
    private final boolean enableLogging;

public Notification( Builder builder ) {

        this.type = builder.type;
        this.recipient = builder.recipient;
        this.subject = builder.subject;
        this.message = builder.message;
        this.retryCount = builder.retryCount;
        this.priority = builder.priority;
        this.enableLogging = builder.enableLogging;
    }

    public static class Builder{
        // Mandatory fields
        private final String type;
        private final String recipient;
        private final String message;

        // Optional fields with default values
        private String subject = null;
        private int retryCount = 3;
        private String priority = "MEDIUM";
        private boolean enableLogging = true;

        Builder(String type, String recipient, String message){
            this.type = type;
            this.recipient =recipient;
            this.message = message;
        }
        public Builder subject(String subject){
            this.subject = subject;
            return this;
        }
        public Builder retryCount(int retryCount){
            this.retryCount = retryCount;
            return this;
        }
        public Builder priority(String priority){
            this.priority = priority;
            return this;
        }
        public Builder enableLogging(boolean enableLogging){
            this.enableLogging = enableLogging;
            return this;
        }

        public Notification build(){
            if(this.type == null || this.type.isBlank() ){
                throw new IllegalArgumentException("Type cannot be null/blank");
            }
            if(this.recipient == null || this.recipient.isBlank()){
                throw new IllegalArgumentException("recipient cannot be null/blank");
            }
            if(this.message == null || this.message.isBlank()){
                throw new IllegalArgumentException("message cannot be null/blank");
            }
            if (retryCount < 0) {
                throw new IllegalArgumentException("Retry count cannot be negative");
            }
            return new Notification(this);
        }
        

    }
    public void send() {
        System.out.println("Sending " + type + " notification");
        System.out.println("Recipient: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Retry Count: " + retryCount);
        System.out.println("Priority: " + priority);
        System.out.println("Logging Enabled: " + enableLogging);
    }


}

public class Builder{
    public static void main(String args[]){
        Notification notification = new Notification.Builder(
            "Email",
            "abc.com",
            "Message"
        )
        .subject("subject")
        .retryCount(2)
        .build();
        notification.send();

    }
}