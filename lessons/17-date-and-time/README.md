# Lesson 17 – Date & Time API (`java.time`)

## Theory
Legacy `Date`, `Calendar`, `SimpleDateFormat` are mutable and error-prone. Use `java.time` (Java 8+): **immutable and thread-safe**.

| Class | Meaning |
|---|---|
| `LocalDate` | date only (2026-12-03) |
| `LocalTime` | time only |
| `LocalDateTime` | date + time, no zone |
| `ZonedDateTime` | date + time + zone |
| `Instant` | point on the UTC timeline (machine time) |
| `Duration` | time-based amount (hours, seconds) |
| `Period` | date-based amount (years, months, days) |
| `DateTimeFormatter` | parsing/formatting (thread-safe) |
| `ZoneId`, `ZoneOffset` | time zones |

Tips: store and transfer as `Instant`/UTC, convert to a zone only for display; use `ChronoUnit.DAYS.between(a, b)`; use `TemporalAdjusters` (`firstDayOfNextMonth`); inject a `Clock` in code so tests are deterministic.

## Practical
`DateTimeDemo.java` – creation, arithmetic, formatting, zones, durations.

## Exercises
1. Compute someone's age in years/months/days from a birth date.
2. Print the next 5 Fridays the 13th.
3. Convert a meeting time from Mumbai to New York and Berlin.

## Quiz
1. `Duration` vs `Period`? *(time-based vs date-based)*
2. Which class represents an instant in UTC? *(`Instant`)*

## Summary
Use `java.time`, keep UTC internally, format only at the edges.
