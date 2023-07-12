# Java 8 Features

Key features introduced in Java 8 (March 2014).

## What's covered

| File | Feature |
|------|---------|
| `LambdaExamples.java` | Lambda expressions, functional interfaces (Function, Predicate, Consumer, Supplier), method references |
| `StreamExamples.java` | Streams API — filter, map, reduce, collect, groupBy, flatMap |
| `OptionalExamples.java` | Optional<T> — safe null handling, map, flatMap, orElse, orElseThrow |
| `DateTimeExamples.java` | New Date/Time API — LocalDate, LocalDateTime, ZonedDateTime, Period, Duration, Instant |

## Key Concepts

- **Lambdas**: `(params) -> expression` — pass behaviour as data
- **Streams**: `collection.stream().filter().map().collect()` — declarative data pipelines
- **Optional**: Explicit contract that a value may be absent — use instead of returning null
- **java.time**: Immutable, thread-safe. Never use `java.util.Date` in new code.

## Running

```bash
javac -d out src/main/java/com/akhilms/java8/*.java
java -cp out com.akhilms.java8.StreamExamples
```
