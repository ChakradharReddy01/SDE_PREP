package org.example.concurrentcollections;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentCache {
    private static final Map<String,String> cache=new ConcurrentHashMap<>();

    public static void main(String[] args) {
        for(int i=0;i<10;i++){
            final int threadNum=i;
            new Thread(()->{
               String key="Key @ "+threadNum;
               for(int j=0;j<3;j++){
                   String value=getCachedValue(key);
                   System.out.println("Thread Name :"+Thread.currentThread().getName()+" : key = "+key+" Value = "+ value);
               }
            }).start();
        }

    }

    private static String getCachedValue(String key) {
        String value=cache.get(key);
        if(value==null){
            value=compute(key);
            cache.put(key,value);
        }
        return value;
    }

    private static String compute(String key) {
        System.out.println("Key "+key+" not present in the cache map I am going to put in it.......");
        try {
            Thread.sleep(500);
        }
        catch (Exception e){
            throw new RuntimeException();
        }
        return "value for "+key;
    }
}
/*
* Concurrent Map

▶ Introduction to Concurrent Map
  > What is ConcurrentMap?
  > Why do we need ConcurrentMap?

▶ Concurrent Map Implementations
  > ConcurrentHashMap
  > ConcurrentSkipListMap
  > ConcurrentLinkedHashMap
  > ConcurrentNavigableMap

▶ Code Demonstration

▶ Internal implementation and working of Concurrent Map

  > Adding an element to concurrent hash map
    1. Hashing and Determining Segment
    2. Acquiring Lock
    3. Insertion in Segment
    4. Releasing Lock

  > Fetching an element from concurrent hash map
    1. Hashing and Determining Segment
    2. Acquiring Lock
    3. Searching in Segment
    4. Releasing Lock
 */