package creational.prototype;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;


//setup and teardown
public class GraphicalObjectTest {

    private static BackgroundRegistry registry;
//    static {
//        registry.store(null,null);
//    }

    @BeforeAll
    public static  void setUp(){
        registry = new BackgroundRegistry();
        BackgroundObject treePrototype = new BackgroundObject(0,0,0,0,BackgroundObjectType.TREE);
        registry.store(BackgroundObjectType.TREE,treePrototype);
    }

    @AfterAll
    public static  void TearDown(){
        registry = null; //new BackgroundRegistry();
//        BackgroundObject treePrototype = new BackgroundObject(0,0,0,0,BackgroundObjectType.TREE);
//        registry.store(BackgroundObjectType.TREE,treePrototype);
    }



    @Test
    public void testCloneObject(){

//        step 3
        BackgroundObject prototype=new BackgroundObject(0,0,0,0,BackgroundObjectType.TREE);



//        step 4
        BackgroundObject clone=prototype.clone();


        List<BackgroundObject> forest=new ArrayList<>();
        for(int i=0;i<1000;i++){
            BackgroundObject treeClone=prototype.clone();
            treeClone.setX(new Random().nextInt(1000));
            treeClone.setY(i);
            forest.add(treeClone);
        }



        assertNotNull(clone,"If clone method is called clone should not be null");
        clone.setX(1);
        clone.setY(1);

        assertNotEquals(prototype,clone,"If prototype is cloned both should not be same");
        assertNotEquals(prototype.getX(),clone.getX(),"If prototype is cloned both should not be same");
        assertNotEquals(prototype.hashCode(),clone.hashCode(),"If prototype is cloned both should not be same");
    }

    @Test
    public void testPrototypeWithRegistry(){
        BackgroundObject prototype=registry.get(BackgroundObjectType.TREE);
        assertNotNull(prototype,"If prototype is null");

        BackgroundObject clone=prototype.clone();
        clone.setX(new Random().nextInt(1000));
        clone.setY(new Random().nextInt(1000));
        assertNotEquals(prototype.getX(),clone.getX(),"If prototype is cloned both should not be same");
        assertNotEquals(prototype.getY(),clone.getY(),"If prototype is cloned both should not be same");

    }
}
