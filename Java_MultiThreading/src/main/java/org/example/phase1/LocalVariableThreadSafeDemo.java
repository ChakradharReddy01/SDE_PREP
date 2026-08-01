package org.example.phase1;


//Local variable are created inside a method every time thread is called the local variable initiated in the thread level.
//Here the value will be 1 everytime
public class LocalVariableThreadSafeDemo {

    public void print() {
        int count = 0; // Local variable (stored in each thread's stack)

        count++;

        System.out.println(Thread.currentThread().getName() +
                " -> count = " + count);
    }

    public static void main(String[] args) {

        LocalVariableThreadSafeDemo demo = new LocalVariableThreadSafeDemo();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                demo.print();
            }
        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                demo.print();
            }
        }, "Thread-2");

        t1.start();
        t2.start();
    }
}


//Why?
//
//Every time print() is called:
//
//A new stack frame is created.
//count is created and initialized to 0.
//It becomes 1.
//The method ends, and count is destroyed.
//
//Each thread has its own stack, so there is no shared data.