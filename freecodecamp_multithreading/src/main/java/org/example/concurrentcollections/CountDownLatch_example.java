package org.example.concurrentcollections;

//# CountdownLatch in Java
//
//`CountDownLatch` is a synchronization utility in the `java.util.concurrent` package that allows **one or more threads to wait until a set of operations performed by other threads completes**.
//
//Think of it like a **gate**.
//
//        * The gate is initially **closed**.
//        * Some worker threads perform their tasks.
//        * Every time one worker finishes, it decreases the count.
//        * When the count reaches **0**, the gate opens and the waiting thread(s) continue.
//
//        ---
//
//        # 1. Why do we need CountDownLatch?
//
//Suppose you have **3 worker threads** that load data from different sources.
//
//        ```
//Worker 1 --> Load Database
//Worker 2 --> Load File
//Worker 3 --> Load API
//```
//
//The main thread should continue **only after all three finish**.
//
//Without `CountDownLatch`, you'd have to manually keep track of all thread completions.
//
//With `CountDownLatch`, Java does it for you.
//
//---
//
//        # 2. How it works
//
//It has two important methods:
//
//        ### `countDown()`
//
//Reduces the count by **1**.
//
//        ```
//Count = 3
//
//Worker 1 finishes
//↓
//
//countDown()
//
//Count = 2
//        ```
//
//        ---
//
//        ### `await()`
//
//Makes the current thread wait until the count becomes **0**.
//
//        ```
//Main Thread
//
//await()
//
//↓
//
//Waiting...
//        ```
//
//When
//
//```
//Count = 0
//        ```
//
//the waiting thread automatically resumes.
//
//---
//
//        # 3. Life Cycle
//
//Suppose
//
//```java
//CountDownLatch latch = new CountDownLatch(3);
//```
//
//Initial count
//
//```
//Count = 3
//        ```
//
//Worker 1 finishes
//
//```
//countDown()
//
//Count = 2
//        ```
//
//Worker 2 finishes
//
//```
//countDown()
//
//Count = 1
//        ```
//
//Worker 3 finishes
//
//```
//countDown()
//
//Count = 0
//        ```
//
//Now
//
//```
//await()
//
//returns
//```
//
//The waiting thread continues execution.
//
//---
//
//        # 4. Example
//
//```java
//import java.util.concurrent.CountDownLatch;

import java.util.concurrent.CountDownLatch;

class Worker extends Thread {

    private CountDownLatch latch;

    Worker(CountDownLatch latch) {
        this.latch = latch;
    }

    public void run() {

        System.out.println(getName() + " started");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }

        System.out.println(getName() + " finished");

        latch.countDown();
    }
}

public class CountDownLatch_example {

    public static void main(String[] args) throws Exception {

        CountDownLatch latch = new CountDownLatch(3);

        new Worker(latch).start();
        new Worker(latch).start();
        new Worker(latch).start();

        System.out.println("Main waiting...");

        latch.await();

        System.out.println("All workers completed");
    }
}
//```
//
//        ### Possible Output
//
//```
//Main waiting...
//
//Thread-0 started
//Thread-1 started
//Thread-2 started
//
//Thread-1 finished
//Thread-2 finished
//Thread-0 finished
//
//All workers completed
//```
//
//Notice:
//
//The main thread does **not** print
//
//```
//All workers completed
//```
//
//until all workers call
//
//```java
//countDown();
//```
//
//        ---
//
//        # 5. Real-world Example
//
//Imagine cooking dinner.
//
//```
//Friend 1 → Makes Rice
//
//Friend 2 → Makes Curry
//
//Friend 3 → Makes Salad
//
//You → Wait
//```
//
//You cannot serve dinner until everyone finishes.
//
//```
//Rice ✔
//Curry ✔
//Salad ✔
//
//        ↓
//
//Serve Dinner
//```
//
//        `CountDownLatch` behaves exactly like this.
//
//        ---
//
//        # 6. When should we use CountDownLatch?
//
//Use it when **one thread must wait for multiple other threads**.
//
//Examples:
//
//        * Wait for multiple files to download
//* Wait for database initialization
//* Wait for microservices to start
//* Wait for multiple APIs to respond
//* Wait for all tasks in parallel processing
//
//---
//
//        # 7. Is it similar to `Thread.join()`?
//
//Yes, but there are important differences.
//
//| Feature                          | `join()`                            | `CountDownLatch`                 |
//        | -------------------------------- | ----------------------------------- | -------------------------------- |
//        | Wait for one thread              | ✅                                   | ✅                                |
//        | Wait for many threads            | ❌ Must call `join()` on each thread | ✅ Single `await()` waits for all |
//        | Works with ExecutorService       | ❌                                   | ✅                                |
//        | Doesn't require `Thread` objects | ❌                                   | ✅                                |
//        | Flexible                         | Low                                 | High                             |
//
//        ### Using `join()`
//
//        ```java
//t1.start();
//t2.start();
//t3.start();
//
//t1.join();
//t2.join();
//t3.join();
//
//System.out.println("Done");
//```
//
//You must remember every thread.
//
//---
//
//        ### Using `CountDownLatch`
//
//        ```java
//CountDownLatch latch = new CountDownLatch(3);
//
//latch.await();
//
//System.out.println("Done");
//```
//
//Any thread (or task) can call `countDown()`, making it work well with `ExecutorService` and thread pools.
//
//---
//
//        # 8. Can multiple threads wait?
//
//Yes.
//
//Many threads can call
//
//```java
//latch.await();
//```
//
//Example
//
//```
//Thread A waiting
//
//Thread B waiting
//
//Thread C waiting
//
//↓
//
//Count becomes 0
//
//        ↓
//
//All three continue
//        ```
//
//        ---
//
//        # 9. Can the count increase?
//
//No.
//
//```
//Initial Count = 5
//
//↓
//
//        4
//
//        ↓
//
//        3
//
//        ↓
//
//        2
//
//        ↓
//
//        1
//
//        ↓
//
//        0
//        ```
//
//The count only decreases and can never increase.
//
//        ---
//
//        # 10. Can we reset the count?
//
//        **No.**
//
//A `CountDownLatch` is a **one-time-use** synchronization aid.
//
//        ```java
//CountDownLatch latch = new CountDownLatch(3);
//```
//
//Once it reaches
//
//```
//        0
//        ```
//
//it stays at `0` forever.
//
//You cannot write
//
//```java
//latch.reset();
//```
//
//because no such method exists.
//
//If you need to reuse the synchronization point for multiple rounds, use **`CyclicBarrier`** or **`Phaser`** instead.
//
//---
//
//        # 11. Internal Working
//
//Suppose
//
//```java
//CountDownLatch latch = new CountDownLatch(3);
//```
//
//        ```
//Count = 3
//
//Main Thread
//                  |
//                          |
//await()
//                  |
//Waiting State
//                  |
//                          -------------------------
//                          |          |            |
//Worker1    Worker2     Worker3
//      |          |            |
//countDown() countDown() countDown()
//      |          |            |
//              2          1            0
//              |
//Gate Opens
//                  |
//Main Thread Continues
//```
//
//        ---
//
//        # 12. Key Methods
//
//| Method                  | Purpose                                                                     |
//        | ----------------------- | --------------------------------------------------------------------------- |
//        | `new CountDownLatch(n)` | Creates a latch with an initial count of `n`.                               |
//        | `await()`               | Blocks until the count reaches `0`.                                         |
//        | `await(timeout, unit)`  | Waits up to a specified time, then returns if the count hasn't reached `0`. |
//        | `countDown()`           | Decrements the count by `1`.                                                |
//        | `getCount()`            | Returns the current count (mainly for debugging or monitoring).             |
//
//        ## Summary
//
//* `CountDownLatch` lets one or more threads wait until a fixed number of operations complete.
//* Create it with an initial count (e.g., `new CountDownLatch(3)`).
//        * Each completed task calls `countDown()`.
//        * Waiting threads call `await()`.
//        * When the count reaches `0`, all waiting threads are released.
//* It is **one-time use** and **cannot be reset**. For reusable synchronization, use `CyclicBarrier` or `Phaser`.
