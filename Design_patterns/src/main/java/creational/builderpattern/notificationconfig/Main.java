package creational.builderpattern.notificationconfig;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        NotificationConfig config =
                NotificationConfig.builder()
                        .channel(Channel.EMAIL)
                        .recipient("abc@gmail.com")
                        .subject("Welcome")
                        .message("Welcome to our application")
                        .priority(Priority.HIGH)
                        .retryCount(5)
                        .scheduledTime(LocalDateTime.now())
                        .attachments("welcome.pdf")
                        .attachments("terms.pdf")
                        .build();

        System.out.println("Channel       : " + config.getChannel());
        System.out.println("Recipient     : " + config.getRecipient());
        System.out.println("Subject       : " + config.getSubject());
        System.out.println("Message       : " + config.getMessage());
        System.out.println("Priority      : " + config.getPriority());
        System.out.println("Retry Count   : " + config.getRetryCount());
        System.out.println("Scheduled Time: " + config.getScheduledTime());
        System.out.println("Attachments   : " + config.getAttachments());
    }
}