package com.study.k8.practise.thread;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // Run an asynchronous task
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000); // Simulate long-running task
                System.out.println("Task completed in background");

                return "Hello";
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        });
        // Attach a callback
//        future.thenRun(() -> System.out.println("Continuation after task"));
//        future.whenComplete((a)-> System.out.println(a));
        System.out.println(future.get());
        // Wait for completion (for demo purposes)
//        future.join(); // Blocks until the future is complete
    }
}
