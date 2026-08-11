package org.example.otherconcepts;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicVariable {
    private static int count=0;
    private static final AtomicInteger atomicCounter=new AtomicInteger();
    private static int SyncCount=0;

    private static int ObjCounter=0;
    private static final Object obj=new Object();

    public synchronized void incrementCount(){
        SyncCount++;
    }

    public void objincrement(){
        synchronized(obj){
            ObjCounter++;
        }

    }
    public static void main(String[] args) {
        AtomicVariable at=new AtomicVariable();

        Thread t1=new Thread(()->{
            for(int i=0;i<10000;i++){
                count++;
                atomicCounter.incrementAndGet();
                at.incrementCount();
                at.objincrement();

            }
        });

        Thread t2=new Thread(()->{
            for(int i=0;i<10000;i++){
                count++;
                atomicCounter.incrementAndGet();
                at.incrementCount();
                at.objincrement();
            }
        });
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(count);
        System.out.println(atomicCounter.get());
        System.out.println(SyncCount);
        System.out.println(ObjCounter);

    }


}
