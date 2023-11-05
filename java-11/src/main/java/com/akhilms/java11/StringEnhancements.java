package com.akhilms.java11;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Java 11 - String API Enhancements
 * Key additions: isBlank, strip, lines, repeat
 */
public class StringEnhancements {

    public static void main(String[] args) {

        // isBlank() — true if empty or only whitespace (unlike isEmpty())
        System.out.println("'  '.isBlank(): " + "  ".isBlank());       // true
        System.out.println("''.isEmpty(): " + "".isEmpty());             // true
        System.out.println("'hi'.isBlank(): " + "hi".isBlank());        // false

        // strip() — unicode-aware trim (better than trim())
        String padded = "  hello world  ";
        System.out.println("strip():      '" + padded.strip() + "'");
        System.out.println("stripLeading: '" + padded.stripLeading() + "'");
        System.out.println("stripTrailing:'" + padded.stripTrailing() + "'");

        // repeat(n)
        String line = "-".repeat(30);
        System.out.println(line);

        String greeting = "Hello! ".repeat(3);
        System.out.println(greeting.stripTrailing());

        // lines() — splits on line terminators, returns Stream<String>
        String multiline = "line one\nline two\nline three\n";
        List<String> lines = multiline.lines()
                .filter(l -> !l.isBlank())
                .map(String::strip)
                .collect(Collectors.toList());
        System.out.println("Lines: " + lines);

        // Practical: count non-blank lines in a text block
        long count = multiline.lines()
                .filter(l -> !l.isBlank())
                .count();
        System.out.println("Non-blank lines: " + count);
    }
}
