package org.example.forkjoin;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

class SearchOcurrenceTask extends RecursiveTask<Integer> {
    int[] arr;
    int start;
    int end;
    int target;
    public SearchOcurrenceTask(int start, int end, int target, int[] arr) {
        this.start = start;
        this.end = end;
        this.target = target;
        this.arr = arr;
    }

    @Override
    protected Integer compute() {
        int size=end-start+1;
        if(size>50){
            int mid=(start+end)/2;
            SearchOcurrenceTask task1=new SearchOcurrenceTask(start,mid,target,arr);
            SearchOcurrenceTask task2=new SearchOcurrenceTask(mid+1,end,target,arr);
        }
        else {
            return search();
        }
        return search();

    }

    private Integer search(){
        int count=0;
        for(int i=start;i<end;i++){
            if(arr[i]==target){
                count++;
            }
        }
        return count;
    }
}
class FJPDemo{
    public static void main(String[] args) {
        int[] arr=new int[100];
        Random random=new Random();
        for(int i=0;i<100;i++){
            arr[i]=random.nextInt(10)+1;
        }
        int target=random.nextInt(10)+1;
        try (ForkJoinPool pool = new ForkJoinPool(Runtime.getRuntime().availableProcessors())) {
            SearchOcurrenceTask task=new SearchOcurrenceTask(0,arr.length-1,target,arr);
            Integer occurrence=pool.invoke(task);
            System.out.println("Arrays is : "+ Arrays.toString(arr));
            System.out.printf("%d found %d times ",target,occurrence);

        }
    }

}