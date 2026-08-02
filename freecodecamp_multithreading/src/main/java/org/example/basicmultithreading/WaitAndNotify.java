package org.example.basicmultithreading;

public class WaitAndNotify {

    private static final Object LOCK=new Object();
    public static void main(String[] args) {
        Thread one=new Thread(()-> {
            try {
                one();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread two=new Thread(()-> {
            try {
                two();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });


        one.start();
        two.start();
    }


    public static void one() throws InterruptedException {
        synchronized (LOCK){
            System.out.println("Hello from method -1");
            LOCK.wait();
            System.out.println("Back again from method - 1");

        }
    }

    public static void two() throws InterruptedException {
        synchronized (LOCK){
            System.out.println("Hello from method -2");
            LOCK.notify();
            System.out.println("Back again from method - 2 after notifying");

        }
    }
}
