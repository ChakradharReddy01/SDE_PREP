package org.example.executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FixedThreadPool {
    public static void main(String[] args) {

        try (ExecutorService service = Executors.newFixedThreadPool(2)) {
            for(int i=0;i<7;i++){
                service.execute(new work(i));
            }
        }

    }
}


class work1 implements Runnable{
    private final int workId;
    public work1(int workId){
        this.workId=workId;
    }

    @Override
    public void run() {
        System.out.println("Task workId  "+workId+" being excuted by thread"+Thread.currentThread().getName());
        try {
            Thread.sleep(500);
        }
        catch (InterruptedException e){
            throw new RuntimeException();
        }

    }
}