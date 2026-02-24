Loading Phase in JVM:
==========================================
The Loading phase is the first step in the Class Loader subsystem. 
It happens after compilation, when the JVM reads .class files and brings them into memory.

Bootstrap Class Loader
=========================================
Also called: Primordial Class Loader
Role: Loads core Java classes from the <JAVA_HOME>/jre/lib directory
Examples: java.lang.*, java.util.*, java.io.*
Special Notes:
Written in native code (not Java)
Parent of all other class loaders
Cannot be accessed directly from Java


Extension Class Loader
==========================================
Also called: Platform Class Loader (Java 9+)
Role: Loads classes from the extension directories, usually jre/lib/ext
Examples: Optional Java packages or extensions like javax.crypto.*
Parent: Bootstrap Class Loader

Application Class Loader
==========================================
Also called: System Class Loader
Role: Loads classes from the application's classpath (e.g., directories, JAR files)
Examples: User-defined classes, third-party libraries
Parent: Extension Class Loader



JVM Linking Phase
===========================================
The Linking phase happens after the Loading phase, before Initialization, and 
ensures that the class is ready for use in memory.

Verification
============================================
Role: Ensures the class file format is correct and bytecode is valid.
Checks include:
Correct class structure
Valid references to other classes, methods, and fields
Bytecode constraints for security

Preparation
===========================================
Role: Allocates memory for static variables in the Method Area and assigns default values.
Note: Variables are not initialized with user-defined values yet.

Resolution
============================================
Role: Converts symbolic references in the class (like class/method names) into direct references (memory addresses).
Example: Resolving java.lang.String reference to actual memory location of String class in Method Area.


Loaded Class (Method Area)
|
v
+-------------------+
|   Verification    |  -> Check bytecode & class format
+-------------------+
|
v
+-------------------+
|    Preparation    |  -> Allocate memory for static vars with default values
+-------------------+
|
v
+-------------------+
|    Resolution     |  -> Convert symbolic refs to direct references
+-------------------+
|
v
Ready for Initialization



JVM Initialization Phase
============================================
The Initialization phase occurs after the Loading and Linking phases. At this point, the class is loaded into memory and 
ready to be used.

Purpose
==============================
Assign user-defined values to static variables
Execute static blocks in the class
Prepare the class for execution



JVM Execution Engine Phase
============================================
The Execution Engine is responsible for actually executing the bytecode loaded into the JVM.
Purpose::
Execute the bytecode instructions in the JVM.
Convert bytecode into machine-level instructions that the processor can understand.
Optimize performance using Just-In-Time (JIT) compilation.
Components of Execution Engine

Interpreter
============================================
Reads bytecode instruction by instruction and executes it.
Slow but simple; no compilation required.
Good for short-running code.

JIT Compiler (Just-In-Time Compiler)
=============================================
Compiles frequently executed (hot) bytecode into native machine code.
Improves performance by avoiding repeated interpretation.
Works during runtime; memory used for storing compiled code.

Garbage Collector (GC) Interface
==============================================
Execution Engine interacts with GC to manage Heap memory.
Automatically removes unreferenced objects.


Initialized Class
|
v
+----------------------+
| Execution Engine     |
+----------------------+
| Interpreter          |  -> Executes bytecode step by step
| JIT Compiler         |  -> Compiles hot code to native code
| GC Interaction       |  -> Manages Heap memory automatically
+----------------------+
|
v
Program Output / Native Calls
