package org.example.phase1;


//Here variable is declared on class instance level when 2 threads of same class created then the value of declare variable
//is depended on both threads. below both threads ran 10 iterations the final value of variable is 20, Because 2 threads are executed.


// This class demonstrates why instance variables are NOT thread-safe.
public class InstanceVariableNotThreadSafeDemo {

    // ---------------------------------------------------------
    // Instance Variable
    // ---------------------------------------------------------
    // This variable belongs to the object.
    // It is stored in HEAP memory.
    // Since both threads use the SAME object (demo),
    // both threads share this variable.
    private int count = 0;

    // ---------------------------------------------------------
    // Increment Method
    // ---------------------------------------------------------
    // This method increases count by 1.
    // Both threads will execute this method simultaneously.
    public  void increment() {

        // count++ is NOT an atomic operation.
        //
        // JVM actually performs:
        //
        // Step 1:
        // Read current value of count
        //
        // Step 2:
        // Add 1
        //
        // Step 3:
        // Store new value back into count
        //
        // Since another thread can interrupt between these
        // steps, incorrect results may occur.
        count++;

        // Print the thread name and updated value.
        System.out.println(
                Thread.currentThread().getName()
                        + " -> count = " + count);
    }

    public static void main(String[] args) {

        // ---------------------------------------------------------
        // Create ONE object
        // ---------------------------------------------------------
        //
        // Heap
        //
        // ---------------------
        // InstanceVariableDemo
        //
        // count = 0
        // ---------------------
        //
        // Both threads will share this object.
        //
        InstanceVariableNotThreadSafeDemo demo =
                new InstanceVariableNotThreadSafeDemo();

        // ---------------------------------------------------------
        // Create Thread-1
        // ---------------------------------------------------------
        Thread t1 = new Thread(() -> {

            // Call increment() 10 times.
            for (int i = 0; i < 10; i++) {

                // Uses SAME object.
                demo.increment();
            }

        }, "Thread-1");

        // ---------------------------------------------------------
        // Create Thread-2
        // ---------------------------------------------------------
        Thread t2 = new Thread(() -> {

            // Call increment() 10 times.
            for (int i = 0; i < 10; i++) {

                // Uses SAME object.
                demo.increment();
            }

        }, "Thread-2");

        // ---------------------------------------------------------
        // Start Thread-1
        // ---------------------------------------------------------
        //
        // start() creates a NEW thread.
        //
        // Thread scheduler decides when it runs.
        //
        t1.start();

        // Start Thread-2
        t2.start();

        // ---------------------------------------------------------
        // Wait for both threads
        // ---------------------------------------------------------
        //
        // Without join(),
        // main() may finish before
        // Thread-1 and Thread-2 complete.
        //
        try {

            // Wait until Thread-1 finishes.
            t1.join();

            // Wait until Thread-2 finishes.
            t2.join();

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        // Print final value.
        System.out.println("\nFinal Count = " + demo.count);
    }
}