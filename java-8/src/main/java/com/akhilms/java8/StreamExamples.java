package com.akhilms.java8;

import java.util.*;
import java.util.stream.*;

/**
 * Java 8 - Streams API
 * Key feature: Declarative, pipeline-style data processing. Replaces verbose for-loops.
 */
public class StreamExamples {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Anna", "Brian", "Catherine");

        // filter + map + collect
        List<String> aNames = names.stream()
                .filter(n -> n.startsWith("A"))
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Names starting with A: " + aNames);

        // sorted + limit
        List<String> topTwo = names.stream()
                .sorted()
                .limit(2)
                .collect(Collectors.toList());
        System.out.println("First 2 sorted: " + topTwo);

        // reduce
        int totalLength = names.stream()
                .mapToInt(String::length)
                .sum();
        System.out.println("Total chars: " + totalLength);

        // count
        long countLong = names.stream()
                .filter(n -> n.length() > 4)
                .count();
        System.out.println("Names longer than 4 chars: " + countLong);

        // joining collector
        String joined = names.stream()
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Joined: " + joined);

        // groupingBy
        Map<Integer, List<String>> byLength = names.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("Grouped by length: " + byLength);

        // flatMap
        List<List<Integer>> nested = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6)
        );
        List<Integer> flat = nested.stream()
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
        System.out.println("Flattened: " + flat);

        // anyMatch / allMatch / noneMatch
        boolean anyA = names.stream().anyMatch(n -> n.startsWith("A"));
        boolean allShort = names.stream().allMatch(n -> n.length() < 20);
        System.out.println("Any starts with A: " + anyA + ", All short: " + allShort);

        // distinct + sorted on integers
        List<Integer> nums = Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5);
        List<Integer> distinctSorted = nums.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Distinct sorted: " + distinctSorted);
    }
}
