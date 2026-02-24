CompletableFuture
====================================
1. CompletableFuture is a class in Java that represents a future result of an asynchronous computation. 
2. It provides methods to handle the result of the computation once it is completed, allowing for non-blocking programming.
3. CompletableFuture can be used to perform tasks asynchronously, chain multiple tasks together, and handle exceptions that may occur during the computation.
4. It is part of the java.util.concurrent package and was introduced in Java 8.

Future vs CompletableFuture
====================================
1. Future is an interface that represents the result of an asynchronous computation, while CompletableFuture is a concrete implementation of the Future interface.
2. Future provides basic methods to check if the computation is complete, retrieve the result, and cancel the computation. However, it does not provide methods for chaining tasks or handling exceptions.
3. CompletableFuture, on the other hand, provides a rich set of methods for chaining tasks together, handling exceptions, and combining multiple CompletableFutures.
4. CompletableFuture allows for more flexible and powerful asynchronous programming compared to Future, making it a preferred choice for handling asynchronous computations in Java.


Limits of Future
=====================================
1. Future does not provide a way to handle exceptions that may occur during the asynchronous computation. If an exception 
   occurs, it will be thrown when trying to retrieve the result using the get() method.
2. Future does not support chaining of tasks. If you want to perform multiple asynchronous operations in sequence, 
   you would need to manually manage the dependencies between them.
3. Future does not provide a way to combine multiple asynchronous computations. If you want to perform multiple tasks in 
   parallel and then combine their results, you would need to manage the synchronization and coordination yourself.
4. Future does not provide a way to handle timeouts. If you want to specify a timeout for the asynchronous computation, 
   you would need to manage it manually using additional code.

runAsync() vs supplyAsync()
=====================================
1. runAsync(): This method is used to execute a Runnable asynchronously. 
   It does not return any result and is typically used for tasks that do not produce a value. 
   It returns a CompletableFuture that completes when the Runnable has been executed.

2. supplyAsync(): This method is used to execute a Supplier asynchronously. 
   It returns a CompletableFuture that holds the result of the Supplier once it is completed. It is typically used 
   for tasks that produce a value and allows you to retrieve the result once the computation is complete.

3. Both runAsync() and supplyAsync() can be used to execute tasks asynchronously, but supplyAsync() is more suitable for tasks that produce a result, while runAsync() is more suitable for tasks that do not produce a value.
4. Both methods can be used with a custom Executor to control the thread pool used for executing the tasks, allowing for better performance and resource management.

Methods of CompletableFuture
=====================================
1. thenApply(): This method is used to apply a function to the result of a CompletableFuture once it is completed. It returns a new CompletableFuture that holds the result of the function application.
2. thenAccept(): This method is used to consume the result of a CompletableFuture once it is completed. It takes a Consumer as an argument and returns a new CompletableFuture that completes when the Consumer has been executed.
3. thenRun(): This method is used to execute a Runnable once a CompletableFuture is completed. It returns a new CompletableFuture that completes when the Runnable has been executed.