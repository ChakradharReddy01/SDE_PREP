package org.example.concurrentcollections;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

//Cyclic Barrier............
public class MultiStageTour {
    private static final int Num_Tourists=5;
    private  static final int Num_stages=3;

    private static  final CyclicBarrier barrier=new CyclicBarrier(Num_Tourists, ()-> System.out.println("Tour guide starts speaking......"));

    static  class Tourist implements Runnable{
        private final int touristId;
        public  Tourist(int touristId){
            this.touristId=touristId;
        }

        public static void main(String[] args) {
            for(int i=0;i<Num_Tourists;i++){
                Thread touristThread=new Thread(new Tourist(i));
                touristThread.start();
            }
        }

        @Override
        public void run() {
           for(int i=0;i<Num_stages;i++){
               try {
                   Thread.sleep(1000);
               }catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               System.out.println("Tourists "+touristId+" arrives at stage "+(i+1));
               try {
                   barrier.await();
               } catch (InterruptedException | BrokenBarrierException e) {
                   throw new RuntimeException(e);
               }
           }
        }


    }
}
/*
Tourists 1 arrives at stage 1
Tourists 2 arrives at stage 1
Tourists 0 arrives at stage 1
Tourists 3 arrives at stage 1
Tourists 4 arrives at stage 1
Tour guide starts speaking......
Tourists 4 arrives at stage 2
Tourists 3 arrives at stage 2
Tourists 0 arrives at stage 2
Tourists 1 arrives at stage 2
Tourists 2 arrives at stage 2
Tour guide starts speaking......
Tourists 2 arrives at stage 3
Tourists 1 arrives at stage 3
Tourists 4 arrives at stage 3
Tourists 3 arrives at stage 3
Tourists 0 arrives at stage 3
Tour guide starts speaking......
*/