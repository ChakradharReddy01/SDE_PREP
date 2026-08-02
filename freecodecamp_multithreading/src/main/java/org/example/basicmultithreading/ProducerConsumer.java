package org.example.basicmultithreading;

import org.example.threadsynchronisation.SynchronisationDemo;

import java.util.*;

public class ProducerConsumer {
    public static void main(String[] args) {
        worker worker=new worker(5,0);
        Thread t1=new Thread(()-> {
            try {
                worker.producer();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread t2=new Thread(()-> {
            try {
                worker.consumer();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        t1.start();
        t2.start();

    }
}


class worker{
    private int sequence=0;
    private final int max;
    private final  int min;
    private final List<Integer> container;
    private final Object LOCK=new Object();

    worker(int max, int min) {
        this.max = max;
        this.min = min;
        this.container=new ArrayList<>();
    }


    public void producer() throws InterruptedException {
        synchronized(LOCK){
            while (true){
                if(container.size()==max){
                    System.out.println("COntainer size is full waiting to remove the items from the container.........");
                    LOCK.wait();
                }
                else{
                    System.out.println(sequence+"  Added to the container......");
                    container.add(sequence++);
                    LOCK.notify();
                }

                Thread.sleep(500);
            }
        }
    }
    public void consumer() throws InterruptedException {
        synchronized(LOCK){
            while (true){
                if(container.size()==min){
                    System.out.println("Container is empty..........");
                    LOCK.wait();
                }
                else{
                    System.out.println(container.removeFirst()+"  Item is removed from the container........");
                    LOCK.notify();
                }
                Thread.sleep(500);
            }
        }
    }
}


/*
* Here is the extracted text from the image:

> **"The producer-consumer problem is a synchronization scenario where one or more producer threads generate data and put it into a shared buffer, while one or more consumer threads retrieve and process the data from the buffer concurrently"**

Diagram labels:

```text
Producer  ───────▶   [ Shared Buffer ]   ◀───────  Consumer
```

The OCR also detected a few stray characters from the diagram lines (such as `|` and `ee`), which are artifacts and not part of the actual text.
*/





/*
* ▷ Ways of creating thread

▷ How to create multiple threads?

▷ Use for loop may be?

▷ Looks like it may not scale!

▷ How about a pool of threads?

▷ ExecutorService to the rescue :)

▷ There are 4 types of ExecutorService
   > SingleThreadExecutor
   > FixedThreadPoolExecutor
   > CachedThreadPool
   > ScheduledExecutor

▷ Let's code these & understand their working!
* */