package org.example.concurrentcollections;

import java.util.concurrent.Exchanger;

public class ExchangerDemo {
    public static void main(String[] args) {
        Exchanger<Integer> exchanger=new Exchanger<>();

        Thread one=new Thread(new FirstThread(exchanger));
        Thread two=new Thread(new SecondThread(exchanger));
        one.start();
        two.start();
    }

}


class FirstThread implements Runnable{
    private final Exchanger<Integer> exchanger;

    FirstThread(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }

    @Override
    public void run() {
        int dataTosend=10;
        System.out.println("FirstThread to send "+dataTosend);
        try {
            Integer received_data=exchanger.exchange(dataTosend);
            System.out.println("First Thread received "+received_data);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

class SecondThread implements Runnable{
    private final Exchanger<Integer> exchanger;

    SecondThread(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(3000);
            int dataTosend=20;
            System.out.println("SecondThread to send "+dataTosend);
            Integer received_data=exchanger.exchange(dataTosend);
            System.out.println("Second Thread received "+received_data);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
