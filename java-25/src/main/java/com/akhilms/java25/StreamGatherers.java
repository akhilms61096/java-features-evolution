package com.akhilms.java25;

import java.util.List;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

/**
 * Java 25 - Stream Gatherers (JEP 485, finalised)
 * Key feature: Custom intermediate stream operations via Gatherer API.
 * Fills the gap between built-in stream ops and collectors.
 * Also includes built-in gatherers in java.util.stream.Gatherers.
 */
public class StreamGatherers {

    public static void main(String[] args) {

        // Built-in Gatherers

        // 1. windowFixed — split stream into fixed-size windows (non-overlapping)
        List<List<Integer>> windows = Stream.iterate(1, n -> n + 1)
                .limit(10)
                .gather(Gatherers.windowFixed(3))
                .toList();
        System.out.println("windowFixed(3): " + windows);
        // [[1,2,3], [4,5,6], [7,8,9], [10]]

        // 2. windowSliding — overlapping windows
        List<List<Integer>> sliding = Stream.of(1, 2, 3, 4, 5)
                .gather(Gatherers.windowSliding(3))
                .toList();
        System.out.println("windowSliding(3): " + sliding);
        // [[1,2,3], [2,3,4], [3,4,5]]

        // 3. scan — running accumulation (like reduce but emits each step)
        List<Integer> runningSum = Stream.of(1, 2, 3, 4, 5)
                .gather(Gatherers.scan(() -> 0, Integer::sum))
                .toList();
        System.out.println("Running sum: " + runningSum);
        // [1, 3, 6, 10, 15]

        // 4. fold — like reduce but always produces a single result wrapped in stream
        // (useful in pipelines where you want to keep the stream type)
        var total = Stream.of(1, 2, 3, 4, 5)
                .gather(Gatherers.fold(() -> 0, Integer::sum))
                .findFirst();
        System.out.println("Fold total: " + total.orElse(0));
        // 15

        // 5. mapConcurrent — like map but runs mapper concurrently (virtual threads)
        List<String> results = Stream.of("a", "b", "c", "d", "e")
                .gather(Gatherers.mapConcurrent(3, s -> s.toUpperCase() + "!"))
                .toList();
        System.out.println("mapConcurrent: " + results);

        // Practical: batch processing — process in groups of N
        System.out.println("\n-- Batch processing with windowFixed --");
        Stream.iterate(1, n -> n + 1)
                .limit(7)
                .gather(Gatherers.windowFixed(3))
                .forEach(batch -> System.out.println("Processing batch: " + batch));
    }
}
