package singleton;
import java.util.*;

public class ConnectionPool {
    public static void main(String[] args) {
        ConnectionPoolEnum pool=ConnectionPoolEnum.INSTANCE;
        pool.getConnection();
        System.out.println(pool.getConnectionCount());


    }
}


//this is called lazy initialization/ on demand initialization here we may face problem when 2 classes are created instance synchronously
// we can implement by eager initialization/initialization
class connpool{
    private static  connpool instance;
    private connpool(){
    }


    public static connpool getInstance(){
        if(instance==null){
            instance=new connpool();
        }
        return instance;
    }
}

//eager initialization/initialization
class connpool_eger{
    private static  final connpool_eger instance=new connpool_eger();
    private connpool_eger(){
    }
    public static connpool_eger getInstance(){
        return instance;
    }
}


// handiling eager initialization by implement synchronously

class connpool_synchronously{
    private static connpool_synchronously instance;
    private connpool_synchronously(){
    }


    public static synchronized connpool_synchronously getInstance(){
        if(instance==null){
            instance=new connpool_synchronously();
        }
        return instance;
    }

}

// more optimised we can implement by double checking
class connpool_doublechecking{
    private static connpool_doublechecking instance;
    private connpool_doublechecking(){
    }


    public static synchronized connpool_doublechecking getInstance(){
        if(instance==null){
//            if(synchronized(connpool_doublechecking.class))
            synchronized (connpool_doublechecking.class)
            {
                if(instance==null){
                    instance=new connpool_doublechecking();
                }
            }
        }
        return instance;
    }

}


// to protect from multiple instances creation by clone


//
//Interview explanation
//
//You can explain it like this:
//
// "Singleton ensures that only one instance of a class exists and provides a global access point to that instance. We make the constructor private so other classes cannot create objects directly. We expose a static getInstance() method to access the singleton.
//
//We can implement it using eager or lazy initialization. Eager initialization is simple and thread-safe because the instance is created during class initialization. Lazy initialization creates the object only when required, but a basic lazy implementation is not thread-safe.
//
//We can make lazy initialization thread-safe using synchronization, but synchronizing the entire method adds locking overhead. A more optimized approach is double-checked locking, where we synchronize only during object creation and use volatile for safe publication."