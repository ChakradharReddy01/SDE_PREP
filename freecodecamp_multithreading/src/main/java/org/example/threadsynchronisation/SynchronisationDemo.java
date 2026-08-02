package org.example.threadsynchronisation;

public class SynchronisationDemo {
    public static  int counter=0;
    public static  int counter1=0;
    public static void main(String[] args) {
        Thread one=new Thread(
                ()-> {
                    for(int i=0;i<10000;i++){
//                        counter++;
                        increment();
                    }
                }
        );

        Thread two=new Thread(
                ()->{
                    for(int i=0;i<10000;i++){
//                        counter++;
                            increment1();
                    }

                }
        );

        one.start();
        two.start();
        try {
            one.join();
            two.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Counter value is "+counter+"-------------"+counter1);
    }
//After adding synchronized only thread can be accessed at a time...............
    private synchronized static void increment(){
        counter++;
    }

    private synchronized static void increment1(){
        counter1++;
    }

}
//This is called RACE Condtion
//Non-Atomic operation.
/*
* Load
* Increment
* set back to the value
* counter=0 ;incrementvalue+=1 -> Thread 1
* counter=0 ;incrementvalue+=1 -> Thread 2
* now counter should be 2 but it 1 --- Inconsistency
* */