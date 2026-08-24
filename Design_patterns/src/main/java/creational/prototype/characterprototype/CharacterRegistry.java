package creational.prototype.characterprototype;

import creational.prototype.notificationservice.Notification;

import java.util.HashMap;
import java.util.Map;

public class CharacterRegistry {
    private final Map<String, Character> prototypes = new HashMap<>();

    public void register(String type, Character prototype) {
        prototypes.put(type, prototype);
    }

    public Character get(String type) {

        Character prototype = prototypes.get(type);


        if (prototype == null) {
            throw new IllegalArgumentException(
                    "Unknown Character type: " + type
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
