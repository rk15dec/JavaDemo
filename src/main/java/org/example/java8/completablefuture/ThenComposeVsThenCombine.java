package org.example.java8.completablefuture;

import java.util.Comparator;
import java.util.concurrent.CompletableFuture;

public class ThenComposeVsThenCombine {
    public static void main(String[] args) {

        //thenCompose is used when to combine two future where one future depends on the result of another future. It is used to flatten the nested structure of CompletableFuture<CompletableFuture<T>> into a single CompletableFuture<T>.

        // thenApply returns a CompletableFuture<CompletableFuture<Integer>>
        // thenApply is used when the function returns a CompletableFuture, resulting in a nested structure (CompletableFuture<CompletableFuture<Integer>>).
        // thenApply is used when you want to transform the result of a CompletableFuture without flattening it.
        // thenApply is useful when you want to perform an additional asynchronous operation that returns a CompletableFuture, but you want to keep the nested structure for further processing.
        CompletableFuture<CompletableFuture<Integer>> cfcf = create(10).thenApply(result -> create(result));
        cfcf.thenAccept(System.out::println);

        // thenCompose returns a CompletableFuture<Integer>
        // thenCompose is used when the function returns a CompletableFuture, and it flattens the result into a single CompletableFuture<Integer>.
        // thenCompose is used when you want to chain asynchronous operations that return CompletableFutures, allowing you to avoid nested structures and work with a single CompletableFuture.
        // thenCompose is useful when you want to perform a sequence of asynchronous operations where each operation depends on the result of the previous one, and you want to work with a single CompletableFuture that represents the entire chain of operations.
        CompletableFuture<Integer> icf = create(10).thenCompose(result -> create(result));
        icf.thenAccept(System.out::println);


        //thenCombine is used when you want to combine the results of two independent CompletableFutures. It takes two CompletableFutures and a BiFunction that combines their results into a single value. The resulting CompletableFuture will complete when both input CompletableFutures have completed, and it will contain the combined result.
        CompletableFuture<Integer> combinedFuture = create(10).thenCombine(create(20), (result1, result2) -> result1 + result2);
        combinedFuture.thenAccept(System.out::println);

    }

    public static int compute (int d ){
        return d * 10;
    }

    public static CompletableFuture<Integer> create (int d){
        return CompletableFuture.supplyAsync(() -> compute(d));
    }
}
