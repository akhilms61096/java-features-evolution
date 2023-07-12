package com.akhilms.java8;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Java 8 - Lambda Expressions & Functional Interfaces
 * Key feature: Pass behaviour as data, eliminate anonymous inner classes.
 */
public class LambdaExamples {

    public static void main(String[] args) {

        // Before Java 8 — anonymous inner class
        Runnable oldWay = new Runnable() {
            @Override
            public void run() {
                System.out.println("Old way: anonymous inner class");
            }
        };

        // Java 8 — lambda
        Runnable lambda = () -> System.out.println("Java 8: lambda expression");

        oldWay.run();
        lambda.run();

        // Function<T, R> — takes input, returns output
        Function<String, Integer> strLength = s -> s.length();
        System.out.println("Length of 'hello': " + strLength.apply("hello"));

        // Predicate<T> — returns boolean
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4));

        // Consumer<T> — consumes, returns nothing
        Consumer<String> printer = s -> System.out.println("Consuming: " + s);
        printer.accept("Java 8 rocks");

        // Supplier<T> — supplies without input
        Supplier<List<String>> listSupplier = ArrayList::new;
        List<String> list = listSupplier.get();
        list.add("supplied item");
        System.out.println("Supplied list: " + list);

        // Method references
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(System.out::println);  // instance method reference

        // BiFunction
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("3 + 4 = " + add.apply(3, 4));
    }
}
