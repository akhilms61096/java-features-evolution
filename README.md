# java-features-evolution

A hands-on reference covering the most important Java features from **Java 8 through Java 25** — one folder per version, runnable examples with clear explanations.

Built as a personal study reference and quick lookup guide.

## Structure

```
java-features-evolution/
├── java-8/    — Lambdas, Streams, Optional, Date/Time API
├── java-11/   — String enhancements, HTTP Client, var in lambdas
├── java-17/   — Records, Sealed Classes, Text Blocks         [LTS]
├── java-21/   — Pattern Matching Switch, Virtual Threads, Sequenced Collections  [LTS]
└── java-25/   — Primitive Patterns, Stream Gatherers, Compact Source Files  [LTS]
```

## Quick Reference

| Version | LTS | Top Features |
|---------|-----|-------------|
| Java 8  |  ✓  | Lambdas, Streams, Optional, java.time |
| Java 11 |  ✓  | String.isBlank/strip/lines, HTTP Client, Predicate.not |
| Java 17 |  ✓  | Records, Sealed Classes, Text Blocks, Pattern instanceof |
| Java 21 |  ✓  | Virtual Threads, Pattern Matching Switch, Sequenced Collections |
| Java 25 |  ✓  | Primitive Patterns, Stream Gatherers, Compact Source Files |

## Why only LTS versions?

LTS releases (8, 11, 17, 21, 25) are what enterprise teams actually adopt. Non-LTS versions (9, 10, 12–16, 18–20, 22–24) introduce features that get finalised in the next LTS — so studying LTS gives you the complete picture without the noise.

## How to use this repo

Each version folder has:
- Runnable `.java` files with inline comments explaining the **why**, not just the what
- A `README.md` summarising key concepts and gotchas

Start from `java-8` if you're new, or jump to the version you need.
