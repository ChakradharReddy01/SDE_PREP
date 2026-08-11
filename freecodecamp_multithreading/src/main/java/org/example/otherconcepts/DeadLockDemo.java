package org.example.otherconcepts;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockDemo {
    private final Lock lockA=new ReentrantLock(true);
    private final Lock lockB=new ReentrantLock(true);
    public void worker1(){
        lockA.lock();
        System.out.println("Lock A acquired by worker");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        lockB.lock();
        System.out.println("Lock B acquired by worker");
        lockA.unlock();
        lockB.unlock();
    }

    public void worker2(){
        lockB.lock();
        System.out.println("Lock B acquired by worker");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        lockA.lock();
        System.out.println("Lock A acquired by worker");
        lockA.unlock();
        lockB.unlock();
    }

    public static void main(String[] args) {
        DeadLockDemo demo=new DeadLockDemo();
        new Thread(demo::worker1,"worker 1").start();
        new Thread(demo::worker2,"worker 2").start();
        new Thread(()->{
            ThreadMXBean bean= ManagementFactory.
                    getThreadMXBean();
            while(true){
                long[] threadId=bean.findDeadlockedThreads();
                if(threadId!=null){
                    System.out.println("deadlock detected...");
                    ThreadInfo[] threadinfo=bean.getThreadInfo(threadId);
                    for(long i:threadId){
                        System.out.println("Thread with id "+i+" dead lock detected.....");
                    }
                    break;
                }
                try{
                    Thread.sleep(500);
                }
                catch (Exception e){
                    throw new RuntimeException();
                }
            }
        }).start();
    }
}
