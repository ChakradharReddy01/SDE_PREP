package org.example.concurrentcollections;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueDemo {
    static  final int queue_capacity=10;
    static BlockingQueue<Integer> taskQueue=new ArrayBlockingQueue<>(queue_capacity);
    public static void main(String[] args) {
        Thread producer=new Thread(()->{
            try {
                for(int i=0;i<20;i++){
                    taskQueue.put(i);
                    System.out.println("Task Produced + "+i);
                    Thread.sleep(100);
                }
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
                );

        Thread consumerOne=new Thread(()->{
            try {
                while(true){
                    int task=taskQueue.take();
                    processTask(task,"consumerOne");
                }
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        );


        Thread consumerTwo=new Thread(()->{
            try {
                while(true){
                    int task=taskQueue.take();
                    processTask(task,"consumerTwo");
                }
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        );

        producer.start();;
        consumerOne.start();
        consumerTwo.start();
    }

    private static void processTask(int task, String consumer) throws InterruptedException {
        System.out.println("Task has procssed by "+consumer+" : "+task);
        Thread.sleep(1000);
        System.out.println("Task has consumed by "+consumer+" : "+task);
    }
}
/*
* Blocking Queue

▶ Introduction to Blocking Queue

  > Blocking Queue Interfaces
    ⇒ BlockingQueue
      >> BlockingDeque
      >> TransferQueue

  > Major implementations
    ⇒ ArrayBlockingQueue
    ⇒ LinkedBlockingQueue
    ⇒ PriorityBlockingQueue
    ⇒ DelayQueue
    ⇒ SynchronousQueue

  > Blocking Queue Operations
    ⇒ put(E e)
    ⇒ take()
    ⇒ offer(E e)
    ⇒ poll()
    ⇒ peek()*/