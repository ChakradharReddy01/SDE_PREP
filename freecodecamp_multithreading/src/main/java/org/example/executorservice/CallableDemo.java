package org.example.executorservice;

import java.util.concurrent.*;

public class CallableDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        try (ExecutorService service = Executors.newFixedThreadPool(2)) {
            Future<Integer> result = service.submit(new ReturnTask());
            System.out.println(result.get(6,TimeUnit.SECONDS));
            System.out.println("Main Thread Execution is compeleted......");
        } catch (TimeoutException e) {
            throw new RuntimeException(e);
        }
    }
}

class ReturnTask implements Callable<Integer>
{


    @Override
    public Integer call() throws Exception {
        Thread.sleep(5000);
        return 12;
    }
}