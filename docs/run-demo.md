Run demo and observe GC / OOM

Compile (maven project):

```
# from repo root
mvn -q -DskipTests package
```

Run examples (adjust heap sizes to force GC/OOM):

1) Trigger frequent young-gen GCs and eventual OOM (heap-based allocations)

```
# small heap so OOM is easier to reproduce
java -Xms32m -Xmx32m -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=./heap.hprof \
  -Xlog:gc*,gc+heap=debug:file=gc.log:time,uptime,level,tags \
  -cp target/classes org.example.MemoryDemo 64 1000 false
```

2) Trigger direct memory OOM (off-heap)

```
java -Xms32m -Xmx32m -XX:MaxDirectMemorySize=16m -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=./heap.hprof \
  -Xlog:gc*,gc+heap=debug:file=gc-direct.log:time,uptime,level,tags \
  -cp target/classes org.example.MemoryDemo 64 1000 true
```

Notes:
- On Java 8, replace `-Xlog:...` with legacy flags: `-verbose:gc -XX:+PrintGCDetails -Xloggc:gc.log`.
- After OOM, analyze `heap.hprof` with Eclipse MAT or VisualVM and inspect `gc.log` for GC pauses.
- Use `jcmd <pid> GC.heap_info` and `jcmd <pid> GC.class_histogram` to inspect a live JVM.

