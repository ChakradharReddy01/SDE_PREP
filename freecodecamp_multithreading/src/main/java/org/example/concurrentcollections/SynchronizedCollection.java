package org.example.concurrentcollections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/*
* Most of the Java collections are not thread safe

Ways to make collections thread safe
    ⇒ Use Collections.synchronize() method
    ⇒ Use the concurrent collections which are synchronized

Downsides of using the Collections.synchronized() approach
    ⇒ Coarse grained locking  -> it is locked only single thread can access at a time
    ⇒ Limited functionality
    ⇒ No Fail Fast Iterators
    ⇒ Performance Overhead
    * These are the disadvantages of using `Collections.synchronizedXXX()` wrappers (like `Collections.synchronizedList()`, `Collections.synchronizedMap()`, etc.) in Java.

---

## 1. Coarse-grained locking

**Meaning:**
The entire collection is protected by **one single lock (monitor)**. Whenever a thread performs any operation, it acquires that lock.

This means **only one thread can access the collection at a time**, even if the operations don't interfere with each other.

### Example

```java
List<Integer> list = Collections.synchronizedList(new ArrayList<>());
```

Suppose:

* Thread A executes

```java
list.add(10);
```

* At the same time Thread B executes

```java
list.contains(5);
```

Although `contains()` only reads data, Thread B **must wait** until Thread A releases the lock.

```
Thread A ---- Lock ---- add()

Thread B ---- Waiting...
```

Only after Thread A finishes:

```
Thread B ---- Lock ---- contains()
```

### Why is this bad?

Imagine 100 threads accessing the collection.

Instead of running concurrently:

```
A
B
C
D
```

they execute one after another:

```
A → B → C → D
```

This reduces concurrency.

---

## 2. Limited functionality

`Collections.synchronizedXXX()` simply wraps an existing collection and synchronizes its existing methods.

It **does not provide advanced concurrent features**.

For example, suppose you want to perform:

```java
if (!map.containsKey(key)) {
    map.put(key, value);
}
```

This is **not atomic**.

Between `containsKey()` and `put()`, another thread may modify the map.

### Example

Thread A:

```java
if (!map.containsKey("A"))
```

Thread B:

```java
map.put("A", 100);
```

Thread A continues:

```java
map.put("A", 200);
```

Now Thread B's value is overwritten.

---

### Concurrent collections solve this

`ConcurrentHashMap` provides atomic methods like:

```java
map.putIfAbsent(key, value);
```

or

```java
map.computeIfAbsent(key, k -> value);
```

These operations are thread-safe and atomic.

---

## 3. No Fail-Fast Iterators (or rather, iteration requires external synchronization)

When iterating over a synchronized collection, **the iterator itself is not automatically synchronized**.

You must manually synchronize the iteration.

### Wrong

```java
List<Integer> list =
    Collections.synchronizedList(new ArrayList<>());

for (Integer i : list) {
    System.out.println(i);
}
```

Another thread modifying the list at the same time may lead to a `ConcurrentModificationException` or inconsistent behavior.

---

### Correct

```java
synchronized (list) {
    for (Integer i : list) {
        System.out.println(i);
    }
}
```

Notice the manual synchronization.

This is easy to forget and can introduce bugs.

---

### Concurrent collections

Classes like `ConcurrentHashMap` and `CopyOnWriteArrayList` provide iterators designed for concurrent use.

For example:

```java
ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();

for (Integer key : map.keySet()) {
    System.out.println(key);
}
```

Other threads can safely add or remove elements while the iteration is in progress. These iterators are **weakly consistent**—they don't throw `ConcurrentModificationException` and may or may not reflect recent updates.

> **Note:** The slide's point "No Fail Fast Iterators" is somewhat misleading. Synchronized collections actually return the underlying collection's fail-fast iterators; the real issue is that **iteration isn't automatically synchronized**, so you must synchronize externally.

---

## 4. Performance Overhead

Every method call acquires and releases a lock.

Example:

```java
list.add(1);
list.get(0);
list.remove(0);
```

Each operation performs:

```
Acquire Lock
↓

Execute Method
↓

Release Lock
```

With many threads:

```
Thread A -> waiting
Thread B -> waiting
Thread C -> waiting
Thread D -> waiting
```

Lots of time is spent waiting for the lock instead of doing useful work.

---

## Why `ConcurrentHashMap` is Faster

Unlike `Collections.synchronizedMap()`, `ConcurrentHashMap` allows multiple threads to access different parts of the map concurrently. Reads generally proceed without locking, and writes use finer-grained synchronization, so contention is much lower.

```
Collections.synchronizedMap()

One Lock
---------
Thread A ✔
Thread B Waiting
Thread C Waiting
Thread D Waiting

ConcurrentHashMap

Bucket 1 → Thread A
Bucket 2 → Thread B
Bucket 3 → Thread C
Bucket 4 → Thread D
```

Multiple threads can make progress simultaneously, leading to much better scalability under high concurrency.

---

### Summary

| Disadvantage                                    | Explanation                                                                                            |
| ----------------------------------------------- | ------------------------------------------------------------------------------------------------------ |
| **Coarse-grained locking**                      | Entire collection uses one lock, so only one thread can access it at a time.                           |
| **Limited functionality**                       | Doesn't provide atomic operations like `putIfAbsent()` or `computeIfAbsent()`.                         |
| **Iteration requires external synchronization** | You must manually synchronize while iterating; otherwise, concurrent modifications can cause problems. |
| **Performance overhead**                        | Every operation acquires the same lock, causing contention and reducing throughput with many threads.  |

Because of these limitations, Java provides the **`java.util.concurrent`** collections (such as `ConcurrentHashMap`, `CopyOnWriteArrayList`, and `ConcurrentLinkedQueue`), which are designed for better scalability and safer concurrent access.

    * */
public class SynchronizedCollection {
    public static void main(String[] args) throws InterruptedException {
//        List<Integer> l =new ArrayList<>();

        List<Integer> l= Collections.synchronizedList(new ArrayList<>());
        Thread t1=new Thread(()->{
            for(int i=0;i<1000;i++){
                l.add(i);
            }
        });

        Thread t2=new Thread(()->{
            for(int i=0;i<1000;i++){
                l.add(i);
            }
        });

        t1.start();
        t2.start();

//        try {
//            t1.join();
//            t2.join();
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }

        t1.join();
        t2.join();

        System.out.println(l.size());

    }
}
