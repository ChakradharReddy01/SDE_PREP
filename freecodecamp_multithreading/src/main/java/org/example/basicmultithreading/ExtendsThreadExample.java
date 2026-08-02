package org.example.basicmultithreading;

public class ExtendsThreadExample {
    public static void main(String[] args) {
        thread1 one=new thread1();
        thread2 two=new thread2();
        one.start();
        two.start();
    }
}

class thread1 extends Thread{
    @Override
    public void run(){
        for(int i=0;i<20;i++){
            System.out.println("Thread 1"+" "+i);
        }
    }
}
class thread2 extends Thread{
    @Override
    public void run(){
        for(int i=0;i<20;i++){
            System.out.println("Thread 2"+" "+i);
        }
    }
}
