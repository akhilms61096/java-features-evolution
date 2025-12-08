package com.akhilms.java25;

/**
 * Java 25 - Stable Value API (JEP 502, preview) & Module Import Declarations (JEP 494)
 * Also covers: Compact Source Files & Instance Main (JEP 495, finalised)
 *
 * Java 25 is the LTS after Java 21 (releasing Sept 2025).
 */
public class Java25MiscFeatures {

    // Instance main method (JEP 495, finalised in Java 25)
    // No need for public static void main(String[] args) in simple programs
    // This is the traditional form — but simple classes can now just have:
    //   void main() { ... }

    void main() {
        System.out.println("=== Java 25 Misc Features ===\n");

        // Module Import Declarations (JEP 494)
        // import module java.base;   <-- imports all exported packages of java.base
        // import module java.sql;    <-- imports all of java.sql at once
        // Reduces boilerplate in files that use many packages from one module
        System.out.println("Module imports (JEP 494):");
        System.out.println("  'import module java.base;' imports all of java.base's packages");
        System.out.println("  Reduces import boilerplate for module-heavy code\n");

        // Stable Values (JEP 502 - preview)
        // Lazily-initialised, effectively-final fields — thread-safe without volatile or synchronized
        System.out.println("Stable Values (JEP 502 - preview):");
        System.out.println("  StableValue<Config> config = StableValue.of();");
        System.out.println("  config.setIfUnset(() -> loadConfig());");
        System.out.println("  // First call computes, subsequent calls return cached — JVM can optimise as constant\n");

        // Compact Source Files (JEP 495)
        System.out.println("Compact Source Files:");
        System.out.println("  Single-file programs no longer need class wrapper or public static void main");
        System.out.println("  Great for scripts, learning, and small utilities\n");

        // Summary of Java 25 highlights
        System.out.println("=== Java 25 Finalised Features Summary ===");
        System.out.println("JEP 488 - Primitive Types in Patterns (see PrimitivePatterns.java)");
        System.out.println("JEP 485 - Stream Gatherers (see StreamGatherers.java)");
        System.out.println("JEP 494 - Module Import Declarations");
        System.out.println("JEP 495 - Compact Source Files & Instance Main Methods");
        System.out.println("JEP 502 - Stable Values (preview)");
        System.out.println("JEP 404 - Generational Shenandoah GC");
        System.out.println("JEP 450 - Compact Object Headers (reduces object memory by ~10-20%)");
    }
}
