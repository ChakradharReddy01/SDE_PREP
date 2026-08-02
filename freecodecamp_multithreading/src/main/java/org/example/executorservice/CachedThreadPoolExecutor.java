package org.example.executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPoolExecutor {
    public static void main(String[] args) {
        try (ExecutorService service = Executors.newCachedThreadPool()) {
            for(int i=0;i<1000;i++){
                service.execute(new work1(i));
            }
        }

    }
}

class work implements Runnable{
    private final int workId;
    public work(int workId){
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
