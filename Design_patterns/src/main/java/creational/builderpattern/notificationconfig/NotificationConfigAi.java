package creational.builderpattern.notificationconfig;


import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
public final class NotificationConfigAi {

    // Required fields
    private final Channel channel;
    private final String recipient;

    // Optional fields
    private final String subject;
    private final String message;
    private final Priority priority;
    private final int retryCount;
    private final LocalDateTime scheduledTime;
    private final List<String> attachments;

    private NotificationConfigAi(Builder builder) {
        this.channel = builder.channel;
        this.recipient = builder.recipient;
        this.subject = builder.subject;
        this.message = builder.message;
        this.priority = builder.priority;
        this.retryCount = builder.retryCount;
        this.scheduledTime = builder.scheduledTime;

        // Defensive copy -> maintains immutability
        this.attachments = List.copyOf(builder.attachments);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        // Required fields
        private Channel channel;
        private String recipient;

        // Optional fields with defaults
        private String subject;
        private String message;
        private Priority priority = Priority.MEDIUM;
        private int retryCount = 3;
        private LocalDateTime scheduledTime;
        private final List<String> attachments = new ArrayList<>();

        private Builder() {
        }

        public Builder channel(Channel channel) {
            this.channel = channel;
            return this;
        }

        public Builder recipient(String recipient) {
            this.recipient = recipient;
            return this;
        }

        public Builder subject(String subject) {
            this.subject = subject;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder priority(Priority priority) {
            this.priority = priority;
            return this;
        }

        public Builder retryCount(int retryCount) {
            this.retryCount = retryCount;
            return this;
        }

        public Builder scheduledTime(LocalDateTime scheduledTime) {
            this.scheduledTime = scheduledTime;
            return this;
        }

        public Builder attachments(String attachment) {
            if (attachment == null || attachment.isBlank()) {
                throw new IllegalArgumentException(
                        "Attachment cannot be null or blank"
                );
            }

            this.attachments.add(attachment);
            return this;
        }

        public NotificationConfigAi build() {
            validate();

            return new NotificationConfigAi(this);
        }

        private void validate() {

            if (channel == null) {
                throw new IllegalArgumentException(
                        "Channel is required"
                );
            }

            if (recipient == null || recipient.isBlank()) {
                throw new IllegalArgumentException(
                        "Recipient is required"
                );
            }

            if (priority == null) {
                throw new IllegalArgumentException(
                        "Priority cannot be null"
                );
            }

            if (retryCount < 0 || retryCount > 10) {
                throw new IllegalArgumentException(
                        "Retry count must be between 0 and 10"
                );
            }
        }
    }
}