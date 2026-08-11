package org.example.locks;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ConditionDemo {
    private static final int MAX_SIZE=5;
    private static final Lock lock=new ReentrantLock();
    private static final Queue<Integer> queue=new LinkedList<>();
    private static final Condition bufferNotfull =lock.newCondition();
    private static final Condition bufferNotempty =lock.newCondition();


    private void producer(int item)throws InterruptedException{
        lock.lock();
        try {
            while (queue.size()==MAX_SIZE){
                bufferNotfull.await();
            }
            queue.offer(item);
            System.out.println("Produced item --> "+item);
            bufferNotempty.signal();
        } finally {
            lock.unlock();
        }

    }

    private void consume()throws InterruptedException{
        lock.lock();
        try {
            while (queue.size()==0){
                bufferNotempty.await();
            }
            System.out.println("consumed item --> "+queue.poll());
            bufferNotfull.signal();
        } finally {
            lock.unlock();
        }

    }
    public static void main(String[] args) {
        ConditionDemo demo=new ConditionDemo();
        Thread producerThread=new Thread(()->{
            try{
                for(int i=1;i<50;i++){
                    demo.producer(i);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread consumerThread=new Thread(()->{
            try{
                for(int i=1;i<=50;i++){
                    demo.consume();
                    Thread.sleep(2000);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        producerThread.start();
        consumerThread.start();

    }
}
