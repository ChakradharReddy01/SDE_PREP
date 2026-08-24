package creational.prototype.notificationservice;

import java.util.HashMap;
import java.util.Map;

public class NotificationRegistry {

    private final Map<String, Notification> prototypes = new HashMap<>();

    public void register(String type, Notification prototype) {
        prototypes.put(type, prototype);
    }

    public Notification get(String type) {

        Notification prototype = prototypes.get(type);


        if (prototype == null) {
            throw new IllegalArgumentException(
                    "Unknown notification type: " + type
            );
        }

        return prototype.clone();
    }

    public void remove(String type) {
        prototypes.remove(type);
    }

    public boolean contains(String type) {
        return prototypes.containsKey(type);
    }
}