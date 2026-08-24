package creational.prototype.notificationservice;

import java.util.HashMap;
import java.util.Map;

public class SMSNotification {
    private String recipient;
    private String message;
    private String priority;
    private Map<String, String> metadata;
    public SMSNotification(String recipient, String message, String priority, Map<String, String> metadata) {
        this.recipient = recipient;
        this.message = message;
        this.priority = priority;
        this.metadata = new HashMap<>(metadata);
    }
    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void addMetadata(String key, String value) {
        this.metadata.put(key, value);
    }


    @Override
    public SMSNotification clone() {
        return new SMSNotification(this.recipient,this.message,this.priority,this.metadata);
    }

    public void print() {
        System.out.println("SMS Notification");
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
        System.out.println("Priority: " + priority);
        System.out.println("Metadata: " + metadata);
    }
}
