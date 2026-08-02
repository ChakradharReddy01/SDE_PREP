package org.example.basicmultithreading;

public class DeamonUserThreadDemo {
    public static void main(String[] args) {
        Thread t1=new Thread(new DeamonHelper());
        Thread t2=new Thread(new Userthread());
        t1.setDaemon(true);
//        t2.setDaemon(true);
        t1.start();
        t2.start();


    }
}


class DeamonHelper implements Runnable{
    @Override
    public void run() {
        int count=0;
        while(count<500){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            count++;
            System.out.println("Deamon Helper is Running.........");
        }
    }
}


class Userthread implements Runnable{
    @Override
    public void run(){
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("User Thread Done with Execution.........");

    }
}

/*
### Daemon and User Threads

* On the basis of surface of execution, threads can be of two types
    * Daemon Threads
    * User Threads

* When a Java program starts the main thread (main() method thread) starts running immediately. We can start child threads from the main thread. The main thread is the last thread to finish execution in normal circumstances, because it has to perform various shutdown operations.

* Daemon threads are intended to be helper threads which can run in background and are of low priority. Eg GC thread

* Daemon threads are terminated by the JVM when all other user threads are terminated (done with their execution)

* So, under normal circumstances, user threads are allowed to terminate once they are done with their execution, however, the daemon threads are shutdown by JVM once all the other threads are done executing.
* */