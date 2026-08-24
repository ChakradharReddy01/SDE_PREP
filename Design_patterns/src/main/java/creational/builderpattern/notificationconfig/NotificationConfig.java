package creational.builderpattern.notificationconfig;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Getter
public class NotificationConfig {
//    Require
        private final Channel channel;
        private final String recipient;


//        optional
        private final String subject;
        private final String message;
        private final Priority priority;
        private final int retryCount;
        private final LocalDateTime scheduledTime;
        private final List<String> attachments;


        private NotificationConfig(Builder builder){
            this.channel=builder.channel;
            this.recipient=builder.recipient;
            this.subject=builder.subject;
            this.message=builder.message;
            this.priority=builder.priority;
            this.retryCount=builder.retryCount;
            this.scheduledTime=builder.scheduledTime;
//            this.attachments=builder.attachments;
            this.attachments = List.copyOf(builder.attachments);
        }
        public static Builder builder() {
            return new Builder();
        }



    public static class Builder{
            private Channel channel;
            private  String recipient;


            //        optional
            private  String subject;
            private  String message;
            private  Priority priority;
            private  int retryCount;
            private  LocalDateTime scheduledTime;
            private  List<String> attachments=new ArrayList<>();

            private Builder builder(){
                return new Builder();
            }

            public Builder channel(Channel channel){
                this.channel=channel;
                return this;
            }

            public Builder recipient(String recipient){
                this.recipient=recipient;
                return this;
            }
            public Builder subject(String subject){
                this.subject=subject;
                return this;
            }
            public Builder message(String message){
                this.message=message;
                return this;
            }
            public Builder priority(Priority priority){
                this.priority=priority;
                return this;
            }
            public Builder retryCount(int retrycount){
                this.retryCount=retrycount;
                return this;
            }
            public Builder scheduledTime(LocalDateTime scheduledtime){
                this.scheduledTime=scheduledtime;
                return this;
            }
            public Builder attachments(String attachments){
                this.attachments.add(attachments);
                return this;
            }

            public NotificationConfig build() {

                validate();

                return new NotificationConfig(this);
            }

            public void validate(){
                if(this.priority==null){
                    this.priority=Priority.MEDIUM;
                }
//                if(this.retrycount<=0){
//                    this.retrycount=3;
//                }
                if (retryCount < 0 || retryCount > 10) {
                    throw new IllegalArgumentException("Retry count must be between 0 and 10");
                }
//                if(this.recipient==null || this.recipient.isEmpty()){
//                    throw new IllegalArgumentException(
//                            "Order must contain at least one item"
//                    );
//                }
                if (recipient == null || recipient.isBlank()) {
                    throw new IllegalArgumentException("Recipient is required");
                }

            }
        }

}
