package com.akhilms.java8;

import java.util.Optional;

/**
 * Java 8 - Optional<T>
 * Key feature: Explicit null handling — eliminates NullPointerException from null returns.
 */
public class OptionalExamples {

    public static void main(String[] args) {

        // Creating Optional
        Optional<String> present = Optional.of("Hello");
        Optional<String> empty = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);

        // isPresent / isEmpty
        System.out.println("present.isPresent(): " + present.isPresent());
        System.out.println("empty.isEmpty(): " + empty.isEmpty());

        // get (only when sure it's present)
        System.out.println("Value: " + present.get());

        // orElse — default if absent
        String result = empty.orElse("default value");
        System.out.println("orElse: " + result);

        // orElseGet — lazy default via supplier
        String lazy = empty.orElseGet(() -> "computed default");
        System.out.println("orElseGet: " + lazy);

        // orElseThrow
        try {
            empty.orElseThrow(() -> new IllegalStateException("No value present"));
        } catch (IllegalStateException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // map — transform value if present
        Optional<Integer> length = present.map(String::length);
        System.out.println("Length of 'Hello': " + length.orElse(0));

        // flatMap — avoid Optional<Optional<T>>
        Optional<String> upper = present.flatMap(s -> Optional.of(s.toUpperCase()));
        System.out.println("Upper: " + upper.orElse(""));

        // filter
        Optional<String> filtered = present.filter(s -> s.startsWith("H"));
        System.out.println("Filtered: " + filtered.orElse("filtered out"));

        // ifPresent — side effect only if present
        present.ifPresent(s -> System.out.println("ifPresent: " + s));

        // Real-world pattern: method returning Optional
        System.out.println(findUserEmail("alice").orElse("no email found"));
        System.out.println(findUserEmail("unknown").orElse("no email found"));
    }

    static Optional<String> findUserEmail(String username) {
        Map<String, String> users = new java.util.HashMap<>();
        users.put("alice", "alice@example.com");
        return Optional.ofNullable(users.get(username));
    }
}
