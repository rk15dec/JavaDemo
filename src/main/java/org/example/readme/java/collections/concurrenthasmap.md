Internal Working of ConcurrentHashMap
--------------------------------------------------------

ConcurrentHashMap is a high-performance, thread-safe Map implementation that allows concurrent read 
and write operations using fine-grained locking and CAS mechanisms. 
Unlike Hashtable, it does not lock the entire map, improving scalability in multi-threaded applications.

ConcurrentHashMap is designed to allow concurrent read and write operations without locking the entire map. 
It achieves this through a segmented locking mechanism. The map is divided into segments, 
and each segment can be locked independently. This allows multiple threads to access different segments of the map simultaneously, 
improving performance in multi-threaded environments.

When a thread wants to read from the map, it can do so without acquiring any locks, allowing for high concurrency. 

When a thread wants to write to the map, it only needs to acquire a lock on the specific segment it is modifying, 
rather than the entire map. This reduces contention and allows for better performance compared to a SynchronizedMap, 
which locks the entire map for each operation.

Diagram:
```
+-------------------+
| ConcurrentHashMap |
+-------------------+
| - segments: Segment[] |
+-------------------+
| + get(key): V     |
| + put(key, value): V |
| + remove(key): V  |
+-------------------+  
        |
        v
+-------------------+
| Segment           |
+-------------------+
| - lock: ReentrantLock |
| - map: HashMap    |
+-------------------+
| + get(key): V     |
| + put(key, value): V |
| + remove(key): V  |
+-------------------+
```
In this diagram, the ConcurrentHashMap contains an array of Segments. Each Segment has its own lock and a HashMap to store the key-value pairs. When a thread wants to perform an operation on the map, it determines which segment to access based on the hash of the key and then acquires the lock for that segment if it needs to perform a write operation. For read operations, it can access the segment without acquiring a lock, allowing for high concurrency.
```java
import java.util.concurrent.ConcurrentHashMap;

Before Java 8, 
ConcurrentHashMap used a segmented locking mechanism where the map was divided into segments, 
and each segment had its own lock. This allowed for concurrent access to different segments of the map without 
locking the entire map.

Java 8 and later versions, 
ConcurrentHashMap use, a different approach called lock-free reads and writes.
In this approach, the map is implemented as a hash table with buckets, and each bucket can be accessed independently.
For read operations, ConcurrentHashMap allows multiple threads to read from the same bucket concurrently without locking. 

For write operations, it uses a combination of locks and atomic operations to ensure thread safety while minimizing contention. 
This allows for better performance in multi-threaded environments compared to the segmented locking mechanism used in earlier 
versions.

CAS (Compare-And-Swap) is a key technique used in the lock-free implementation of ConcurrentHashMap.
CAS is an atomic operation that compares the current value of a variable with an expected value and, if they match, 
updates the variable to a new value. This allows for thread-safe updates without the need for locks, 
as multiple threads can attempt to update the same variable concurrently without blocking each other.


ConcurrentHashMap
        |
        v
+----------------------+
| Node<K,V>[] table    |
+----------------------+
        |
        v
Each bucket contains:
   |
   +--> Node (Linked List)
   |
   +--> TreeNode (Red-Black Tree if > 8 elements)
