Java Memory Management
====================================
At runtime, the JVM creates a set of runtime data areas. These include:

1. Heap Memory
2. Stack Memory
3. Method Area (Implemented as Metaspace in Java 8+)
4. Program Counter (PC) Register
5. Native Method Stack


Heap Memory
===========================
The Heap is the runtime data area where all class instances and arrays are allocated. It is shared among all threads and is the 
primary area for garbage collection (GC). The Heap is divided into two main generations:

1. Young Generation: Where new objects are allocated. It is further divided into Eden Space and Survivor Spaces.
2. Old Generation (Tenured Generation): Where long-lived objects are promoted after surviving multiple GC cycles in the Young Generation.
Tuning Parameters:
-XX:InitialHeapSize → initial heap size
-XX:MaxHeapSize → maximum heap size
-XX:NewSize → initial size of the Young Generation
-XX:MaxNewSize → maximum size of the Young Generation
-XX:SurvivorRatio → ratio of Eden to Survivor spaces
OutOfMemoryError can occur if the heap is exhausted, often due to memory leaks or excessive object creation.

Young Generation:
============================
- Eden Space: Where new objects are allocated. It is the largest part of the Young Generation.
- Survivor Spaces: Two smaller spaces (S0 and S1) that hold objects that have survived one or more GC cycles in the Eden Space. Objects are copied between these spaces during GC.
- Garbage Collection: The Young Generation is collected using a minor GC, which is typically fast and occurs frequently.
- Promotion to Old Generation: Objects that survive multiple minor GCs are promoted to the Old Generation.
- Tuning Parameters:
  -XX:NewSize → initial size of the Young Generation
  -XX:MaxNewSize → maximum size of the Young Generation
  -XX:SurvivorRatio → ratio of Eden to Survivor spaces
- OutOfMemoryError can occur if the Young Generation is exhausted, often due to creating many short-lived objects.
- GC Algorithms: Common algorithms for collecting the Young Generation include Serial GC, Parallel GC, and G1 GC.
- GC Tuning: Adjusting the size of the Young Generation and the Survivor spaces can help optimize GC performance and reduce pause times.
- GC Logs: Enabling GC logging can help analyze GC behavior and identify performance issues related to the Young Generation.
- GC Tuning Tips: 
  - If you have many short-lived objects, consider increasing the size of the Young Generation.
  - If you see frequent minor GCs, it may indicate that the Young Generation is too small.
  - If you see long GC pause times, it may indicate that the Old Generation is too small or that there are many long-lived objects.
  - Monitoring GC performance and tuning the heap size can help improve application performance and reduce memory-related issues.
  - GC Tuning Tools: Tools like VisualVM, JConsole, and Java Mission Control can help monitor GC performance and analyze memory usage.
  - GC Tuning Best Practices: Regularly monitor GC performance, adjust heap sizes based on application needs, and consider using different GC algorithms based on the application's workload and performance requirements.

Old Generation:
============================
- The Old Generation (also known as the Tenured Generation) is where long-lived objects are promoted after surviving multiple GC cycles in the Young Generation.
- Objects that survive a certain number of minor GCs in the Young Generation are promoted to the Old Generation.
- The Old Generation is collected using a major GC (also known as a full GC), which is typically slower than a minor GC and can cause longer pause times.
- Tuning Parameters:
  -XX:InitialHeapSize → initial heap size (affects Old Generation size)
  -XX:MaxHeapSize → maximum heap size (affects Old Generation size)
- OutOfMemoryError can occur if the Old Generation is exhausted, often due to memory leaks or long-lived objects that are not properly released.
- GC Algorithms: Common algorithms for collecting the Old Generation include Serial GC, Parallel GC, CMS GC, and G1 GC.
- GC Tuning: Adjusting the size of the Old Generation can help optimize GC performance and reduce pause times.
- GC Logs: Enabling GC logging can help analyze GC behavior and identify performance issues related to the Old Generation.
- GC Tuning Tips:
  - If you have many long-lived objects, consider increasing the size of the Old Generation.
  - If you see frequent full GCs, it may indicate that the Old Generation is too small.
  - If you see long GC pause times, it may indicate that the Old Generation is too small or that there are many long-lived objects.
  - Monitoring GC performance and tuning the heap size can help improve application performance and reduce memory-related issues.
  - GC Tuning Tools: Tools like VisualVM, JConsole, and Java Mission Control can help monitor GC performance and analyze memory usage.
  - GC Tuning Best Practices: Regularly monitor GC performance, adjust heap sizes based on application needs, and consider using different GC algorithms based on the application's workload and performance requirements.

Java Stack Memory – Summary
===============================
Stores method call frames, local variables, and control flow information.
Each thread has its own Stack, making it thread-local and not shared.
LIFO structure: Last-In-First-Out for method calls.
Stack Frame Components:
Local Variables: Primitive types and object references.
Operand Stack: Used for intermediate calculations and method calls.
Return Address: Stores the point to return after method execution.
Stack Size:
-XX:ThreadStackSize → thread stack size (default varies by platform)
StackOverflowError occurs when the stack exceeds its limit, often due to deep recursion or large local variable usage.

Java Method Area / Metaspace – Summary
=========================================
Stores class-level data: class definitions, static variables, method bytecode, and runtime constant pool.
Implemented as Metaspace in Java 8+, which uses native memory instead of heap.
Shared among all threads; not thread-local.
Class Loading & Unloading
Classes are loaded into the Method Area when first referenced.
Class unloading occurs when no longer referenced, but is less predictable than heap GC.
Metaspace can grow dynamically, but can lead to OutOfMemoryError if native memory is exhausted.
Tuning Parameters:
-XX:MetaspaceSize → initial Metaspace size
-XX:MaxMetaspaceSize → maximum Metaspace size
-XX:ClassUnloadingWithConcurrentMark → enable class unloading during GC


Program Counter (PC) Register
==========================================
Each thread has its own PC Register, making it thread-local.
Stores the address of the currently executing instruction.
Used for method execution and control flow.
Not directly tunable, but important for thread execution and context switching. 

Native Method Stack
===========================================
Used for executing native methods (written in languages like C/C++).
Separate from Java Stack; can have its own size limits.
Tuning Parameters:
-XX:NativeMemoryTracking → enable native memory tracking
-XX:NativeMemoryTracking=summary → summary of native memory usage
-XX:NativeMemoryTracking=detail → detailed native memory usage
OutOfMemoryError can occur if native memory is exhausted, especially when using many native libraries or large native allocations.



Java Memory Model Changes in Java 8 – Summary
============================================
Java 8 introduced several changes to the memory model, including:
1. Metaspace: Replaced the PermGen space with Metaspace, which uses native memory instead of heap memory for class metadata. 
   This allows for more flexible memory management and reduces the likelihood of OutOfMemoryError due to class metadata exhaustion.
2. Lambda Expressions: Java 8 introduced lambda expressions, which can lead to increased memory usage due to the creation of 
   additional objects (e.g., lambda classes). This can impact memory management and GC performance, especially if many lambda 
   expressions are used in the application.
3. Stream API: The Stream API can also lead to increased memory usage due to the creation of intermediate objects
   (e.g., stream pipelines). This can impact memory management and GC performance, especially if large collections are processed 
   using streams.
4. Default Methods: Java 8 introduced default methods in interfaces, which can lead to increased memory usage due to the creation 
   of additional method implementations. This can impact memory management and GC performance, especially if many interfaces with 
   default methods are used in the application.


PermGen vs Metaspace – Summary
===========================================
PermGen (Permanent Generation) was used in Java 7 and earlier to store class metadata, static variables, and method bytecode. 
It was part of the heap memory and had a fixed size, which could lead to OutOfMemoryError if the PermGen space was exhausted.

Metaspace, introduced in Java 8, replaced PermGen and uses native memory instead of heap memory for class metadata. 
This allows for more flexible memory management and reduces the likelihood of OutOfMemoryError due to class metadata exhaustion. 
However, it can still lead to OutOfMemoryError if native memory is exhausted, especially when using many native libraries or 
large native allocations. Tuning parameters for Metaspace include -XX:MetaspaceSize and -XX:MaxMetaspaceSize, which control 
the initial and maximum size of the Metaspace.