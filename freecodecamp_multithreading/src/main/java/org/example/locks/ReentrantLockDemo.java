package org.example.locks;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo {
    private final ReentrantLock lock=new ReentrantLock();
    public int shared=0;

    public void methodA(){
        lock.lock();
        try{
            shared++;
            System.out.println("Method A shared Data is = "+shared);
            methodB();
        }finally {
            lock.unlock();
        }
    }

    public void methodB(){
        lock.lock();
        try {
            shared--;
            System.out.println("Method B shared data = "+shared);
//            System.out.println(lock.getHoldCount());

        }finally {
            lock.unlock();
        }

    }
    public static void main(String[] args) throws InterruptedException {
        ReentrantLockDemo reentrant=new ReentrantLockDemo();
        for(int i=0;i<5;i++){
            Thread t1=new Thread(reentrant::methodA);
            t1.start();
            t1.join();
            System.out.println(reentrant.lock.getHoldCount());
        }

    }
}
