package org.example.basicmultithreading;

public class RunnableThreadExample {
    public static void main(String[] args) {
        Thread t1=new Thread(new thread_one());
        Thread t2=new Thread(new thread_two());
        t1.start();;
        t2.start();

//        Implement thread 3 by using lambda expression

        Thread t3=new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i=0;i<20;i++){
                    System.out.println("Thread 3"+" "+i);
                }
            }
        });

        t3.start();

        Thread t4=new Thread(() -> {
            for(int i=0;i<20;i++){
                System.out.println("Thread 4"+" "+i);
            }
        });

        t4.start();

    }
}

class thread_one implements Runnable{

    @Override
    public void run() {
        for(int i=0;i<10;i++){
            System.out.println("Thread 1"+" "+i);
        }

    }
}

class thread_two implements Runnable{

    @Override
    public void run() {
        for(int i=0;i<10;i++){
            System.out.println("thread 2"+" "+i);
        }

    }
}

