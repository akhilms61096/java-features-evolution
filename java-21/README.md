# Java 21 Features

Key features finalised in Java 21 (September 2023) — LTS release.

## What's covered

| File | Feature |
|------|---------|
| `PatternMatchingSwitch.java` | Pattern matching for switch — type patterns, guarded patterns (`when`), null handling |
| `VirtualThreadExamples.java` | Virtual threads — `Thread.ofVirtual()`, `Executors.newVirtualThreadPerTaskExecutor()` |
| `SequencedCollectionsExamples.java` | Sequenced Collections — `getFirst()`, `getLast()`, `addFirst()`, `reversed()` |

## Key Concepts

- **Pattern Matching Switch**: Combines `instanceof` check + cast + deconstruct in a single `case` clause. `when` adds a guard condition. Compiler enforces exhaustiveness with sealed types.
- **Virtual Threads**: JVM-managed lightweight threads. Blocking a virtual thread doesn't block an OS thread — JVM parks it and schedules another. One virtual thread per request in Spring Boot is now viable. Enable with `spring.threads.virtual.enabled=true` in Spring Boot 3.2+.
- **Sequenced Collections**: New interfaces `SequencedCollection`, `SequencedSet`, `SequencedMap` — unified `getFirst/getLast/addFirst/addLast/reversed()` across all ordered collection types.

## Virtual Threads in Spring Boot (practical note)

```properties
# application.properties — enables virtual threads for Tomcat and @Async
spring.threads.virtual.enabled=true
```

## Running

```bash
javac -d out src/main/java/com/akhilms/java21/*.java
java -cp out com.akhilms.java21.VirtualThreadExamples
```
