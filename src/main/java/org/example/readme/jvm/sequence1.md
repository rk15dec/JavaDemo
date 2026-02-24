Step 1: .java file
+---------------------------+
| MyProgram.java            |
| - Source code             |
+---------------------------+
|
v
Step 2: Compilation
+---------------------------+
| javac Compiler            |
| - Converts .java → .class |
|   (bytecode)              |
+---------------------------+
|
v
Step 3: Class Loader
+---------------------------+
| Class Loader Subsystem    |
| - Loads .class files into |
|   Method Area / Metaspace |
| - Parent delegation:      |
|   Bootstrap → Extension → |
|   Application             |
+---------------------------+
|
v
Step 4: Loading Phase
+---------------------------+
| Loading                   |
| - Finds .class file       |
| - Reads binary data       |
| - Creates Class object    |
| - Stores metadata in      |
|   Method Area             |
+---------------------------+
|
v
Step 5: Linking Phase
+---------------------------+
| Linking                   |
| 1. Verification: checks   |
|    bytecode & structure   |
| 2. Preparation: allocates |
|    memory for static vars |
|    with default values    |
| 3. Resolution: converts   |
|    symbolic refs to direct|
|    memory references      |
+---------------------------+
|
v
Step 6: Initialization Phase
+---------------------------+
| Initialization            |
| - Static vars get user-   |
|   defined values          |
| - Static blocks executed  |
| - Class ready for runtime |
+---------------------------+
|
v
Step 7: Runtime Memory Setup
+---------------------------+
| Memory Areas              |
| - Heap: objects & arrays  |
|   (Young + Old Gen)       |
| - Method Area / Metaspace:|
|   class metadata & statics|
| - Stack: local vars & refs|
| - Native Stack: native    |
|   method calls            |
| - PC Register: current    |
|   instruction per thread  |
+---------------------------+
|
v
Step 8: Execution Engine
+---------------------------+
| Execution Engine          |
| - Interpreter: executes   |
|   bytecode instruction by |
|   instruction             |
| - JIT Compiler: compiles  |
|   hot code to native code |
| - Interacts with GC       |
+---------------------------+
|
v
Step 9: Garbage Collection (GC)
+---------------------------+
| Garbage Collector         |
| - Frees unreachable objs  |
| - Minor GC: Young Gen     |
| - Major/Full GC: Old Gen  |
+---------------------------+
|
v
Step 10: Native Interface
+---------------------------+
| JNI / Native Interface    |
| - Calls OS-level APIs     |
| - Access native libraries |
+---------------------------+
|
v
Program Execution Complete
