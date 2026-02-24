Interview Q&A — JVM Memory & GC (short answers)

1. What is the difference between JDK, JRE, and JVM?
- JDK: Java Development Kit (compiler, tools, includes JRE).
- JRE: Java Runtime Environment (JVM + standard libraries).
- JVM: Java Virtual Machine, executes bytecode and manages memory.

2. Name JVM memory areas and what they store.
- Heap: Java objects and arrays.
- Stack: per-thread frames and local variables.
- Metaspace: class metadata (native memory in Java 8+).
- Direct/Native memory: off-heap buffers and native allocations.
- Code Cache: JIT-compiled code.

3. Why does JVM use generations (Young/Old)?
- Observes that most objects die young. Young gen GC (copying) is fast; promoting survivors reduces cost.

4. How does minor GC work?
- Minor GC collects the young generation: live objects in Eden are copied to a Survivor space; survivors age, and some are promoted to Old when they reach tenuring threshold.

5. Explain TLABs.
- Thread-Local Allocation Buffers: small per-thread regions inside Eden for fast, uncontended allocation.

6. What triggers a full GC?
- Old gen fills up, explicit System.gc (can trigger), or certain metadata/direct memory pressure; full GC collects whole heap and is typically stop-the-world.

7. How does Metaspace differ from PermGen?
- PermGen (pre-Java8) stored class metadata in heap; Metaspace (Java8+) moves it to native memory, reducing some OOMs but adds native limits.

8. How to diagnose an OutOfMemoryError for heap?
- Enable heap dumps on OOM, capture heap with `jmap`/`jcmd`, analyze with MAT/VisualVM, inspect largest objects and GC roots.

9. What GC would you choose for low-latency requirements?
- Consider ZGC or Shenandoah (very low pause), or tune G1GC with pause targets; avoid Parallel GC.

10. How to limit direct buffer memory?
- Use `-XX:MaxDirectMemorySize=<size>`; also ensure ByteBuffer.allocateDirect() usage is bounded.

11. What is fragmentation and how does it affect GC?
- Fragmentation: free memory scattered in small blocks so large objects can't be allocated even though total free memory is enough; compaction or a different GC can help.

12. How to capture GC logs on Java 11?
- Use `-Xlog:gc*,gc+heap=debug:file=gc.log:time,uptime,level,tags` for detailed logs.

13. Why would you use `jcmd` over `jmap`?
- `jcmd` is newer, provides many safe diagnostic commands (heap_info, GC.run), and is preferred for production-sensitive operations.

14. What is a safe way to get a heap histogram of live objects?
- `jcmd <pid> GC.class_histogram` or `jmap -histo:live <pid>` (prefer jcmd for modern JVMs).

15. How are Java threads' stacks sized and tuned?
- `-Xss<size>` sets per-thread stack size. Smaller stacks allow more threads but risk StackOverflowError with deep recursion.


