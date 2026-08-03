package org.example.concurrentcollections;

import java.util.concurrent.CountDownLatch;

public class Resturant {
    public static void main(String[] args) throws InterruptedException {
        int nunberofchef=3;

        CountDownLatch latch=new CountDownLatch(nunberofchef);
        new Thread(new chef("Chef A","Pizza",latch)).start();
        new Thread(new chef("Chef B","Burger",latch)).start();
        new Thread(new chef("Chef c","salads",latch)).start();

        latch.await();

        System.out.println("All dishes are done let's serve for the customers......");
    }
}

class chef implements Runnable{
    private final String name;
    private final String dish;
    private final CountDownLatch Latch;

    chef(String name, String dish, CountDownLatch latch) {
        this.name = name;
        this.dish = dish;
        Latch = latch;
    }

    @Override
    public void run() {

        try{
            System.out.println(name+" is preparing "+dish);
            Thread.sleep(2000);
            System.out.println(name+" had finished "+dish);
            Latch.countDown();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}