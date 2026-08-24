package creational.prototype.notificationservice;


import java.util.HashMap;
import java.util.Map;



public class EmailNotification implements Notification {
    private String recipient;



    private String message;
    private String priority;
    private Map<String, String> metadata;

    public EmailNotification(String recipient, String message, String priority, Map<String, String> metadata) {
        this.recipient = recipient;
        this.message = message;
        this.priority = priority;
        this.metadata = new HashMap<>(metadata);
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }


    public void addMetadata(String key, String value) {
        this.metadata.put(key, value);
    }


    @Override
    public EmailNotification clone() {
        return new EmailNotification(this.recipient,this.message,this.priority,this.metadata);
    }


    public void print() {
        System.out.println("Email Notification");
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
        System.out.println("Priority: " + priority);
        System.out.println("Metadata: " + metadata);
    }
}
