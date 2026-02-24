package org.example.java8.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureExample {
    public static void main(String[] args) {

        System.out.println("Main thread: " + Thread.currentThread().getName());

        // 1️⃣ runAsync WITHOUT Executor (uses ForkJoinPool.commonPool)
        CompletableFuture<Void> runAsyncDefault = CompletableFuture.runAsync(() -> {
            System.out.println("runAsync (default) thread: " + Thread.currentThread().getName());
        });

        // 2️⃣ supplyAsync WITHOUT Executor (uses ForkJoinPool.commonPool)
        CompletableFuture<String> supplyAsyncDefault = CompletableFuture.supplyAsync(() -> {
            System.out.println("supplyAsync (default) thread: " + Thread.currentThread().getName());
            return "Result from supplyAsync (default)";
        });

        // Create custom Executor
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // 3️⃣ runAsync WITH custom Executor
        CompletableFuture<Void> runAsyncCustom = CompletableFuture.runAsync(() -> {
            System.out.println("runAsync (custom executor) thread: " + Thread.currentThread().getName());
        }, executor);

        // 4️⃣ supplyAsync WITH custom Executor
        CompletableFuture<String> supplyAsyncCustom = CompletableFuture.supplyAsync(() -> {
            System.out.println("supplyAsync (custom executor) thread: " + Thread.currentThread().getName());
            return "Result from supplyAsync (custom executor)";
        }, executor);

        // Get results (wait for completion)
        runAsyncDefault.join();
        runAsyncCustom.join();

        System.out.println(supplyAsyncDefault.join());
        System.out.println(supplyAsyncCustom.join());

        executor.shutdown();
    }
}
