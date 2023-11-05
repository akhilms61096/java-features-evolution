package com.akhilms.java11;

import java.util.function.Predicate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Java 11 - var in Lambda Parameters
 * Also: Collection.toArray(), Predicate.not()
 */
public class VarAndMiscExamples {

    public static void main(String[] args) {

        // var in lambda parameters (Java 11) — allows annotations on lambda params
        // Functionally same as omitting type, but needed when you want @NonNull etc.
        List<String> names = List.of("Alice", "", "Bob", "  ", "Charlie");

        // Predicate.not() — negate a method reference cleanly
        List<String> nonBlank = names.stream()
                .filter(Predicate.not(String::isBlank))
                .collect(Collectors.toList());
        System.out.println("Non-blank: " + nonBlank);

        // Before Java 11 you had to write: .filter(s -> !s.isBlank())
        // Predicate.not is cleaner with method references

        // Collection.toArray(IntFunction) — type-safe array from collection
        String[] array = nonBlank.toArray(String[]::new);
        System.out.println("Array length: " + array.length);

        // var in lambda — useful with annotations
        List<String> upper = names.stream()
                .filter(Predicate.not(String::isBlank))
                .map((@SuppressWarnings("unused") var s) -> s.strip().toUpperCase())
                .collect(Collectors.toList());
        System.out.println("Upper: " + upper);

        // Files.readString / writeString (Java 11) shown conceptually
        System.out.println("\n-- Files API additions (Java 11) --");
        System.out.println("Files.readString(path)  -- reads entire file as String (UTF-8 default)");
        System.out.println("Files.writeString(path) -- writes String to file");
        System.out.println("Files.isSameFile(p1,p2) -- existed before but now more robust");
    }
}
