package creational.prototype.notificationservice;

import java.util.HashMap;
import java.util.Map;

public class NotificationClient {
    public static void main(String[] args) {
        Map<String, String> metadata = new HashMap<>();
        metadata.put("source", "onboarding");
        metadata.put("language", "english");

        // Create original prototype
        EmailNotification emailnotification =
                new EmailNotification(
                        "user@gmail.com",
                        "Welcome to our application",
                        "HIGH",metadata
                );

        EmailNotification emailCopy=emailnotification.clone();
        emailCopy.setRecipient("admin@gmail.com");
        emailCopy.addMetadata("department", "IT");
        emailCopy.addMetadata("language", "Telugu");

        emailnotification.print();
        emailCopy.print();

    }
}
