package creational.prototype;

import java.util.HashMap;
import java.util.Map;



public class BackgroundRegistry {
    private Map<BackgroundObjectType, BackgroundObject> registry=new HashMap<>();
    public void store(BackgroundObjectType backgroundObjectType, BackgroundObject backgroundObject){
        registry.put(backgroundObjectType, backgroundObject);
    }

    public BackgroundObject get(BackgroundObjectType backgroundObjectType){
        return registry.get(backgroundObjectType);
    }
}
