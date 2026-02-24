# Java Program Execution Sequence (JVM Model)

---

## Step 1: Source Code (.java file)
```
+---------------------------+
| MyProgram.java            |
| - Source code             |
+---------------------------+
```

---

## Step 2: Compilation
```
+---------------------------+
| javac Compiler            |
| - Converts .java → .class |
|   (bytecode)              |
+---------------------------+
```

---

## Step 3: Class Loading
```
+---------------------------+
| Class Loader Subsystem    |
| - Loads .class files      |
| - Loads into Method Area  |
+---------------------------+
```

---

## Step 4: Linking
```
+-------------------------------+
| Linking                      |
| 1. Verification              |
| 2. Preparation (static vars)  |
| 3. (Optional) Resolution      |
+-------------------------------+
```

---

## Step 5: Initialization
```
+---------------------------+
| Initialization            |
| - Static variables init   |
| - Static blocks executed  |
+---------------------------+
```

---

## Step 6: Runtime Memory Layout
```
+----------------------------------+
| Heap (Objects & Arrays)          |
|   - Young/Old Generation         |
+----------------------------------+
| Method Area / Metaspace          |
|   - Class metadata, statics      |
+----------------------------------+
| Java Stack                       |
|   - Local vars per thread        |
+----------------------------------+
| Native Stack                     |
|   - Native method frames         |
+----------------------------------+
| PC Register                      |
|   - Current instruction/thread   |
+----------------------------------+
```

---

## Step 7: Execution Engine
```
+----------------------------------+
| Execution Engine                 |
| - Interpreter: executes bytecode |
| - JIT Compiler: compiles hot code|
+----------------------------------+
```

---

## Step 8: Garbage Collection (GC)
```
+----------------------------------+
| GC (Heap Memory)                 |
| - Minor GC: Young Gen            |
| - Major/Full GC: Old Gen         |
| - Frees unreachable objects      |
+----------------------------------+
```

---

## Step 9: Native Interface
```
+----------------------------------+
| JNI / Native Interface           |
| - Calls OS-level APIs            |
| - Access native libraries        |
+----------------------------------+
```

---

> **Tip for Interviews:**
> - Be ready to explain each step and the role of memory areas (Heap, Stack, Method Area, etc.).
> - Diagrams help visualize the flow from source code to execution and memory management.
