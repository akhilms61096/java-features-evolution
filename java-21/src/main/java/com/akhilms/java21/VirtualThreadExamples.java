package com.akhilms.java21;

import java.util.concurrent.*;
import java.util.List;

/**
 * Java 21 - Virtual Threads (JEP 444, finalised)
 * Key feature: Lightweight threads managed by JVM, not OS.
 * Run millions of threads without the overhead of platform threads.
 * Game-changer for high-throughput microservices.
 */
public class VirtualThreadExamples {

    // Simulates a blocking I/O call (DB query, HTTP call, etc.)
    static String fetchData(String source) throws InterruptedException {
        Thread.sleep(100); // simulating I/O wait
        return "Data from " + source + " [thread=" + Thread.currentThread().getName() + "]";
    }

    public static void main(String[] args) throws Exception {

        // 1. Create a virtual thread directly
        Thread vt = Thread.ofVirtual().start(() ->
                System.out.println("Hello from virtual thread: " + Thread.currentThread().isVirtual())
        );
        vt.join();

        // 2. Virtual thread factory
        ThreadFactory factory = Thread.ofVirtual().name("worker-", 0).factory();
        Thread t = factory.newThread(() -> System.out.println("Named virtual thread: " + Thread.currentThread().getName()));
        t.start();
        t.join();

        // 3. ExecutorService with virtual threads (most common usage in Spring apps)
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {

            long start = System.currentTimeMillis();

            // Submit 1000 "blocking" tasks — would exhaust platform thread pool, trivial for virtual threads
            List<Future<String>> futures = new java.util.ArrayList<>();
            for (int i = 0; i < 1000; i++) {
                final String source = "source-" + i;
                futures.add(executor.submit(() -> fetchData(source)));
            }

            int completed = 0;
            for (Future<String> f : futures) {
                f.get(); // wait for result
                completed++;
            }

            long elapsed = System.currentTimeMillis() - start;
            System.out.println("Completed " + completed + " tasks in " + elapsed + "ms using virtual threads");
            // ~100ms for 1000 tasks — platform threads would take ~100s (10 threads * 100ms * 100 batches)
        }

        // 4. StructuredTaskScope — Java 21 preview (shown conceptually)
        System.out.println("\n-- StructuredTaskScope (preview in Java 21) --");
        System.out.println("Allows fork/join structured concurrency:");
        System.out.println("  try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {");
        System.out.println("      var user  = scope.fork(() -> fetchUser(id));");
        System.out.println("      var order = scope.fork(() -> fetchOrder(id));");
        System.out.println("      scope.join().throwIfFailed();");
        System.out.println("      return new Response(user.get(), order.get());");
        System.out.println("  }");
    }
}
