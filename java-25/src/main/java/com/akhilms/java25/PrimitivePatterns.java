package com.akhilms.java25;

/**
 * Java 25 - Primitive Types in Patterns (JEP 488, finalised)
 * Key feature: Primitives (int, long, double, boolean) can now be used in pattern matching
 * and instanceof checks — eliminates the int/Integer split inconsistency.
 */
public class PrimitivePatterns {

    // Before Java 25: primitives couldn't be used in pattern matching switch
    // You had to box to Integer, or use if-else chains

    static String classifyHttpStatus(int statusCode) {
        return switch (statusCode) {
            case int i when i >= 100 && i < 200 -> "1xx Informational: " + i;
            case int i when i >= 200 && i < 300 -> "2xx Success: " + i;
            case int i when i >= 300 && i < 400 -> "3xx Redirection: " + i;
            case int i when i >= 400 && i < 500 -> "4xx Client Error: " + i;
            case int i when i >= 500 && i < 600 -> "5xx Server Error: " + i;
            default                              -> "Unknown status: " + statusCode;
        };
    }

    static String describeValue(Object obj) {
        return switch (obj) {
            case int i    -> "primitive int: " + i;
            case long l   -> "primitive long: " + l;
            case double d -> "primitive double: " + d;
            case boolean b -> "primitive boolean: " + b;
            case String s  -> "String: " + s;
            case null      -> "null";
            default        -> "other: " + obj;
        };
    }

    // instanceof with primitives
    static void instanceofDemo(Object value) {
        if (value instanceof int i) {
            System.out.println("It's an int: " + i * 2);
        } else if (value instanceof double d) {
            System.out.println("It's a double: " + (d + 0.5));
        }
    }

    public static void main(String[] args) {
        System.out.println(classifyHttpStatus(200));
        System.out.println(classifyHttpStatus(404));
        System.out.println(classifyHttpStatus(500));
        System.out.println(classifyHttpStatus(301));

        System.out.println(describeValue(42));
        System.out.println(describeValue(3.14));
        System.out.println(describeValue(true));
        System.out.println(describeValue("hello"));

        instanceofDemo(10);
        instanceofDemo(2.71828);
    }
}
