Garbage Collector
===========================
1. The Garbage Collector (GC) is responsible for automatically managing memory in Java applications. 
2. It identifies and removes objects that are no longer in use, freeing up memory for new object allocations. 
3. The GC operates primarily on the Heap memory, where objects are allocated. It uses various algorithms to determine which objects are 
   eligible for garbage collection and when to perform GC cycles. 
4. The GC can be triggered automatically by the JVM when memory is low, or it can be invoked manually by calling System.gc(), although 
   this is generally not recommended as it does not guarantee that GC will occur. 
5. The GC helps prevent memory leaks and ensures efficient memory usage, but it can also introduce performance overhead if not properly 
   tuned. 
6. Understanding how the GC works and how to optimize it is crucial for developing high-performance Java applications. 
7. Tuning the GC involves adjusting heap sizes, selecting appropriate GC algorithms, and monitoring GC performance to minimize pause 
   times and maximize throughput. 
8. Common GC algorithms include Serial GC, Parallel GC, CMS GC, and G1 GC, each with its own advantages and trade-offs. 
9. Regularly monitoring GC performance and adjusting settings based on application needs can help improve application performance and 
   reduce memory-related issues. Tools like VisualVM, JConsole, and Java Mission Control can assist in monitoring GC performance and 
   analyzing memory usage to identify potential issues and optimize GC behavior.

Types of Garbage Collectors
===========================
1. Serial GC: A simple, single-threaded GC that is suitable for small applications with low memory requirements. It performs GC in a single thread, which can lead to longer pause times.
2. Parallel GC: A multi-threaded GC that is designed for applications with larger heaps and higher throughput requirements. It performs GC in multiple threads, which can reduce pause times compared to Serial GC.
3. CMS GC (Concurrent Mark-Sweep GC): A low-pause GC that performs most of its work concurrently with the application threads. It is designed to minimize pause times, but it can lead to fragmentation and may not be suitable for applications with high allocation rates.
4. G1 GC (Garbage-First GC): A server-style GC that is designed for applications with large heaps and high throughput requirements. It divides the heap into regions and performs GC in a way that minimizes pause times while maximizing throughput. It is suitable for applications with large heaps and high allocation rates.

Use of GC in Java 8
===========================
1. In Java 8, the default GC is the Parallel GC, which is suitable for most applications. 
   However, developers can choose to use other GC algorithms based on their specific needs and performance requirements.
2. Java 8 introduced the G1 GC as an option for applications that require low pause times and high throughput. 
   It is designed to handle large heaps and can be a good choice for applications with high allocation rates.
3. Developers can use JVM options to select the desired GC algorithm and tune GC performance based on their application's needs. 
   For example, -XX:+UseG1GC can be used to enable the G1 GC, while -XX:+UseConcMarkSweepGC can be used to enable the CMS GC.
4. It is important to monitor GC performance and adjust settings as needed to ensure optimal performance and minimize pause times. Tools like VisualVM, JConsole, and Java Mission Control can help analyze GC behavior and identify potential issues related to GC performance in Java 8 applications