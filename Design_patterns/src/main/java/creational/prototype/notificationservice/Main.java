package creational.prototype.notificationservice;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // Create Registry
        NotificationRegistry registry = new NotificationRegistry();

        // Create metadata
        Map<String, String> emailMetadata = new HashMap<>();
        emailMetadata.put("source", "onboarding");
        emailMetadata.put("language", "english");

        // Create prototypes
        EmailNotification emailPrototype =
                new EmailNotification(
                        "default@gmail.com",
                        "Welcome to our application",
                        "HIGH",
                        emailMetadata
                );

        // Register prototype
        registry.register("email", emailPrototype);

        // Get cloned object from Registry
        EmailNotification email1 =
                (EmailNotification) registry.get("email");

        // Modify clone
        email1.setRecipient("user1@gmail.com");

        EmailNotification email2 =
                (EmailNotification) registry.get("email");

        email2.setRecipient("user2@gmail.com");

        System.out.println("Email 1:");
        email1.print();

        System.out.println();

        System.out.println("Email 2:");
        email2.print();

        System.out.println();

        System.out.println("Prototype:");
        emailPrototype.print();
    }
}