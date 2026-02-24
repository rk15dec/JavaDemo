# JDK & JVM Memory Management — Interview Prep

![JVM Model](../../../../../../../docs/jvm-model.png)
https://techvidvan.com/tutorials/java-virtual-machine/
## JVM Model Explanation

The JVM (Java Virtual Machine) is the core component responsible for running Java programs. The diagram above illustrates the main subsystems and memory areas involved in Java execution:

### 1. Class Loader Subsystem
- **Purpose:** Loads `.class` files into the JVM.
- **Phases:**
  - **Loading:** Loads class bytecode using Bootstrap, Extension, and Application class loaders.
  - **Linking:** Verifies bytecode, prepares memory for static fields, and resolves references.
  - **Initialization:** Initializes static variables and executes static blocks.
- **Interview Tip:** Class loaders enable dynamic loading and isolation of classes.

### 2. Runtime Data Area
- **Method Area:** Stores class metadata, static variables, and method code (part of Metaspace in modern JVMs).
- **Heap:** Main memory for all Java objects; managed by the Garbage Collector.
- **Stack:** Each thread has its own stack for method calls and local variables. Stack frames are created per method invocation.
- **Native Method Stack:** Supports native (non-Java) code execution, such as C/C++ via JNI.
- **PC Register:** Each thread has a Program Counter (PC) register to track the current instruction.
- **Interview Tip:** OutOfMemoryError and StackOverflowError are linked to these areas.

### 3. Execution Engine
- **Interpreter:** Executes bytecode instructions one by one.
- **JIT Compiler:** Compiles frequently executed bytecode into native machine code for performance.
- **Garbage Collector:** Automatically reclaims memory from unreachable objects in the heap.
- **Interview Tip:** JIT and GC tuning are key for performance.

### 4. Native Method Interface (JNI) & Native Method Library
- **JNI:** Allows Java code to call and be called by native applications/libraries (e.g., C/C++).
- **Native Method Library:** Contains platform-specific native code.
- **Interview Tip:** Native memory leaks can occur if JNI code is not managed properly.

---

Files added:
- docs/memory-guide.md — concise guide and diagrams (ASCII) on JVM memory.
- docs/qa.md — 15 common interview Q&A with model answers.
- src/main/java/org/example/MemoryDemo.java — small program to allocate heap/direct memory for GC/OOM demonstrations.
- docs/run-demo.md — commands to run the demo and collect GC logs and heap dumps.

Quick start:
1. Build:
   mvn -DskipTests package
2. Run demo (example):
   java -Xms32m -Xmx32m -XX:+HeapDumpOnOutOfMemoryError -Xlog:gc*:file=gc.log -cp target/classes org.example.MemoryDemo 64 1000
