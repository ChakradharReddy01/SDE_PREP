package org.example.concurrentcollections;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArray {
    public static void main(String[] args) {
        Simulation simulate=new Simulation();
        simulate.simulate();

    }
}


class Simulation {
    private final List<Integer> list;

    Simulation() {
        this.list = new CopyOnWriteArrayList<>();
        this.list.addAll(Arrays.asList(0,0,0,0,0,0,0,0,0,0));
    }


    public void simulate(){
        Thread one=new Thread(new writeTask(list));
        Thread two=new Thread(new writeTask(list));
        Thread three=new Thread(new writeTask(list));
        Thread four=new Thread(new ReadTask(list));

        one.start();
        two.start();
        three.start();
        four.start();

    }
}
class ReadTask implements  Runnable{

    private final List<Integer> list;
    public ReadTask( List<Integer> list){
        this.list=list;
    }
    @Override
    public void run(){
        while (true){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(list);//+"Reader Thread");
        }
    }
}

class writeTask implements Runnable{
    private final List<Integer> list;
    private Random random;
    public writeTask( List<Integer> list){
        this.list=list;
        random=new Random();
    }
    @Override
    public void run(){
        while (true){
            try {
                Thread.sleep(1200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            list.set(random.nextInt(list.size()),random.nextInt(10));
        }
    }
}