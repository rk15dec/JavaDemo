JDK & JVM Memory Management — Interview Guide

Learning objective

- Be able to explain JDK/JRE/JVM, identify JVM memory areas, describe heap layout and object lifecycle (allocation, minor/major GC, promotion), and demonstrate basic diagnostic commands and flags.

Audience level: Junior to Mid (Java 8+; notes for Java 11+ where relevant)

Topics covered

1. JDK vs JRE vs JVM
2. JVM runtime components & lifecycle
3. JVM memory areas: Heap, Stack, Metaspace, Direct/Native, Code Cache
4. Heap layout: Young (Eden + Survivor0 + Survivor1) and Old/Tenured
5. Object allocation path and TLABs
6. GC types and algorithms (Minor vs Major/Full; Parallel, CMS, G1, Shenandoah/ZGC brief note)
7. GC phases: mark, copy/evacuate, sweep, compact, concurrent phases
8. Metaspace vs PermGen (Java 8+ change)
9. Stack frames, JNI/native memory, and DirectByteBuffer
10. Common failure modes and triage workflow

Diagram 1 — JVM Memory Layout (ASCII fallback)

[Metaspace / Class Metadata]
[Code Cache (JIT compiled methods)]
[ Heap ------------------------------------------------- ]
[  Young Generation: Eden | Survivor0 | Survivor1        ]
[  Old / Tenured                                      ]
[------------------------------------------------------]
[ Direct / Native Memory (off-heap) ]
[ Thread Stacks (one per thread)    ]

Labels to know: Eden, S0, S1, Tenured/Old, Metaspace, DirectMemory, ThreadStacks, CodeCache

Diagram 2 — Object lifecycle & promotion (ASCII)

Allocate -> Eden (TLAB fast alloc) ->
    if Minor GC triggered:
        live objects -> copy to Survivor -> age++
        if age >= tenuringThreshold -> promote to Old
    else -> remain in Eden until next GC

Diagram 3 — GC phases (simplified timeline)

[MinorGC: Stop-the-world -> Evacuate/copy (Eden->Survivors) -> Resume]
[ConcurrentMark -> Remark (pause) -> Evacuate/Compact Old -> Resume]

Key concepts (short)

- Why generational: Most objects die young. Optimizing for the common case (short-lived objects) reduces work and pause times.
- TLABs (Thread-Local Allocation Buffers): reduce contention for object allocation.
- Promotion: objects that survive several GCs are promoted to Old; the threshold is tunable and depends on GC.
- GC algorithms trade latency vs throughput: Parallel (throughput), CMS (low pause, concurrent; older), G1 (balanced, region-based), ZGC/Shenandoah (very low pause, concurrent compaction).

Metaspace vs PermGen

- Java 7/8: PermGen stored class metadata in the JVM heap; caused tuning and OOM issues.
- Java 8+: Metaspace moved class metadata to native memory; controlled with `-XX:MaxMetaspaceSize` (optional).

Common errors and meanings

- java.lang.OutOfMemoryError: Java heap space — heap exhausted (increase `-Xmx`, find leak with heap dump).
- java.lang.OutOfMemoryError: Metaspace — too many classes or classloader leaks (inspect classloader, tune `-XX:MaxMetaspaceSize`).
- java.lang.OutOfMemoryError: Direct buffer memory — unbounded `ByteBuffer.allocateDirect()` usage; limit via `-XX:MaxDirectMemorySize`.
- java.lang.StackOverflowError — too deep recursion or very large stack frames; tune `-Xss` or fix recursion.

Diagnostic workflow (quick)

1. Reproduce locally with a reduced heap size to make the problem visible.
2. Enable GC logging and heap dumps: `-Xlog:gc*:file=gc.log:time,level` (Java 9+) or legacy `-verbose:gc -Xloggc:gc.log -XX:+PrintGCDetails`.
3. Run `jcmd <pid> GC.heap_info`, `jmap -histo:live <pid>`, `jstack <pid>` for thread dumps, and `jcmd <pid> GC.heap_dump /path/dump.hprof` to capture heap.
4. Analyze heap with Eclipse MAT or VisualVM to find largest objects and GC roots.
5. Fix leak (release references, cache trimming), or tune heap/GC based on findings.

Quick flags summary

- Heap sizing: `-Xms<size>` initial heap, `-Xmx<size>` max heap.
- Metaspace: `-XX:MaxMetaspaceSize=<size>` (optional).
- Direct memory: `-XX:MaxDirectMemorySize=<size>`.
- GC logging (Java 9+): `-Xlog:gc*,gc+heap=debug:file=gc.log:time,uptime,level,tags`
- Heap dump on OOM: `-XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/tmp/heap.hprof`

References and next steps

- Tools: `jcmd`, `jmap`, `jstat`, `jstack`, `jinfo`, `jcmd GC.heap_dump`.
- When preparing for interviews: be ready to sketch the memory layout and explain a pause timeline for a GC example.


