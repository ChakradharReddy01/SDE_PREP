package org.example.executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CPUIntensiveTask {
    public static void main(String[] args) {
        int cores=Runtime.getRuntime().availableProcessors();
        ExecutorService service= Executors.newFixedThreadPool(cores);
        System.out.println("Created Thread pool with "+cores+" cores");

        for(int i=0;i<20;i++){
            service.execute(new CPUTask());
        }

    }
}

class CPUTask implements  Runnable{

    @Override
    public void run() {
        System.out.println("Some CPU intensive task is done by "+Thread.currentThread().getName());
    }
}