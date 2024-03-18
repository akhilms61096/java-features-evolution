# Java 17 Features

Key features finalised in Java 17 (September 2021) — LTS release.

## What's covered

| File | Feature |
|------|---------|
| `RecordExamples.java` | Records — immutable data classes, compact constructors, custom methods |
| `SealedClassExamples.java` | Sealed classes/interfaces, pattern matching switch (exhaustive) |
| `TextBlockExamples.java` | Text blocks for JSON, SQL, HTML; `formatted()`, `indent()` |

## Key Concepts

- **Records**: Replace POJOs/DTOs. Auto-generates constructor, accessors (`name()` not `getName()`), `equals`, `hashCode`, `toString`. Fields are final — immutable by design.
- **Sealed Classes**: `sealed interface Foo permits A, B, C` — compiler enforces exhaustiveness in switch expressions. Great for modelling domain types with a fixed set of subtypes (Result, ApiResponse, Event types).
- **Text Blocks**: `"""..."""` — indentation is stripped relative to the closing `"""`. Use `formatted()` for interpolation. No escaping needed for quotes inside.

## Why Java 17 matters
- LTS release — most enterprise codebases (including Spring Boot 3) require Java 17 minimum
- Records + Sealed + Pattern Matching together enable algebraic data types in Java

## Running

```bash
javac -d out src/main/java/com/akhilms/java17/*.java
java -cp out com.akhilms.java17.RecordExamples
```
