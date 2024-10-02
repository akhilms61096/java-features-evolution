package com.akhilms.java21;

import java.util.List;
import java.util.SequencedCollection;

/**
 * Java 21 - Sequenced Collections (JEP 431)
 * Key feature: Unified API for ordered collections with defined first/last element access.
 * Fixes the inconsistency: List had get(0), Deque had peekFirst(), SortedSet had first()...
 */
public class SequencedCollectionsExamples {

    public static void main(String[] args) {

        // List now implements SequencedCollection
        SequencedCollection<String> list = new java.util.ArrayList<>(
                List.of("Alice", "Bob", "Charlie", "Dave")
        );

        // Unified API — same methods work on List, LinkedList, TreeSet etc.
        System.out.println("First: " + list.getFirst());   // was: list.get(0)
        System.out.println("Last:  " + list.getLast());    // was: list.get(list.size()-1)

        list.addFirst("Zara");     // was: list.add(0, "Zara")
        list.addLast("Eve");       // was: list.add("Eve")
        System.out.println("After addFirst/addLast: " + list);

        list.removeFirst();        // was: list.remove(0)
        list.removeLast();         // was: list.remove(list.size()-1)
        System.out.println("After removeFirst/removeLast: " + list);

        // reversed() — returns a reversed view (not a copy)
        SequencedCollection<String> reversed = list.reversed();
        System.out.println("Reversed view: " + reversed);

        // Works on LinkedHashSet (SequencedSet)
        java.util.SequencedSet<String> set = new java.util.LinkedHashSet<>(List.of("a", "b", "c", "d"));
        System.out.println("\nSequencedSet first: " + set.getFirst());
        System.out.println("SequencedSet last:  " + set.getLast());
        System.out.println("SequencedSet reversed: " + set.reversed());

        // SequencedMap — LinkedHashMap now has sequenced view
        java.util.SequencedMap<String, Integer> map = new java.util.LinkedHashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);
        System.out.println("\nSequencedMap firstEntry: " + map.firstEntry());
        System.out.println("SequencedMap lastEntry:  " + map.lastEntry());
        System.out.println("SequencedMap reversed:   " + map.reversed());
    }
}
