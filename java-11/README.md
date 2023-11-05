# Java 11 Features

Key features introduced in Java 11 (September 2018) — first LTS after Java 8.

## What's covered

| File | Feature |
|------|---------|
| `StringEnhancements.java` | `isBlank()`, `strip()`, `stripLeading()`, `stripTrailing()`, `lines()`, `repeat()` |
| `HttpClientExamples.java` | New `java.net.http.HttpClient` — sync GET/POST, async with CompletableFuture |
| `VarAndMiscExamples.java` | `var` in lambda params, `Predicate.not()`, `Collection.toArray(IntFunction)` |

## Key Concepts

- **`strip()` vs `trim()`**: `strip()` is Unicode-aware — handles all whitespace characters, not just ASCII space
- **`isBlank()`**: Returns true for empty OR whitespace-only strings — cleaner than `isEmpty()` for validation
- **`HttpClient`**: Built-in HTTP/2 client — no need for Apache HttpClient or OkHttp for basic use cases
- **`Predicate.not()`**: `Predicate.not(String::isBlank)` is cleaner than `s -> !s.isBlank()` in stream pipelines
- **`lines()`**: Returns a `Stream<String>` split on line terminators — better than `split("\n")`

## Running

```bash
javac -d out src/main/java/com/akhilms/java11/*.java
java -cp out com.akhilms.java11.StringEnhancements
```
