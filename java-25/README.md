# Java 25 Features

Key features in Java 25 (September 2025) — LTS release after Java 21.

## What's covered

| File | Feature |
|------|---------|
| `PrimitivePatterns.java` | Primitive types in patterns (JEP 488) — `int`, `double`, `boolean` in switch/instanceof |
| `StreamGatherers.java` | Stream Gatherers (JEP 485) — `windowFixed`, `windowSliding`, `scan`, `fold`, `mapConcurrent` |
| `Java25MiscFeatures.java` | Module imports (JEP 494), Compact source files (JEP 495), Stable Values (JEP 502) |

## Key Concepts

- **Primitive Patterns**: `case int i when i > 0` — finally closes the gap between `int` and `Integer` in pattern matching. No more manual boxing.
- **Stream Gatherers**: Custom intermediate operations for streams. Built-in: `windowFixed(n)` for batch processing, `windowSliding(n)` for rolling windows, `scan` for running totals, `mapConcurrent` for parallel mapping with virtual threads.
- **Compact Source Files**: `void main()` without `public static` — Java is now viable as a scripting language.
- **Stable Values**: Thread-safe lazy initialisation without `volatile` — JVM can treat them as constants for JIT optimisation.

## Java 25 at a glance

```
JEP 488 - Primitive Types in Patterns       ← finalised
JEP 485 - Stream Gatherers                  ← finalised
JEP 494 - Module Import Declarations        ← finalised
JEP 495 - Compact Source Files              ← finalised
JEP 502 - Stable Values                     ← preview
JEP 450 - Compact Object Headers            ← ~10-20% memory reduction per object
JEP 404 - Generational Shenandoah GC        ← lower GC pause times
```

## Running (requires Java 25 EA or final)

```bash
javac --enable-preview --release 25 -d out src/main/java/com/akhilms/java25/*.java
java --enable-preview -cp out com.akhilms.java25.StreamGatherers
```
