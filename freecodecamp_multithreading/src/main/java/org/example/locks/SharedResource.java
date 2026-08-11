package org.example.locks;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SharedResource {
    private int count=0;
    private final ReadWriteLock lock=new ReentrantReadWriteLock();
    public void increment(){
        lock.writeLock().lock();
        try {
            count++;
            System.out.println(Thread.currentThread().getName()+" writes "+count);
        }
        finally {
            lock.writeLock().unlock();
        }
    }

    public void getValue(){
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName()+" reads "+count);
        }
        finally {
            lock.readLock().unlock();
        }
    }

    public static void main(String[] args) {
        SharedResource Resource=new SharedResource();
        for(int i=0;i<2;i++){
            Thread readerThread=new Thread(()->{
               for(int j=0;j<3;j++){
                   Resource.getValue();
               }
            });
            readerThread.setName("Reader Thread "+(i+1));
            readerThread.start();
        }

        Thread writerThread=new Thread(()->{
            for(int i=0;i<5;i++){
                Resource.increment();
            }
        });
        writerThread.setName("WriterThread");
        writerThread.start();
    }

}
