package creational.singleton;

public class connpool_protectfromclone implements Cloneable{
    private static connpool_protectfromclone instance;
    private connpool_protectfromclone(){
    }


    public static synchronized connpool_protectfromclone getInstance(){
        if(instance==null){
//            if(synchronized(connpool_doublechecking.class))
            synchronized (connpool_protectfromclone.class)
            {
                if(instance==null){
                    instance=new connpool_protectfromclone();
                }
            }
        }
        return instance;
    }

    @Override
    public Object clone() throws CloneNotSupportedException{
        throw new CloneNotSupportedException(
                "Cloning of Singleton is not allowed"
        );

    }
//    @Override
//    protected Object clone() throws CloneNotSupportedException {
//        throw new CloneNotSupportedException(
//                "Cloning of Singleton is not allowed"
//        );
//    }



}
