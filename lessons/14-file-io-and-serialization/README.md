# Lesson 14 – File I/O (NIO.2), Streams & Serialization

## Theory
- **`java.nio.file`** (preferred): `Path`, `Paths`/`Path.of`, `Files`.
  - `Files.writeString`, `readString`, `readAllLines`, `lines` (lazy stream – close it!), `write`, `copy`, `move`, `delete`, `exists`, `createDirectories`, `walk`, `list`, `size`.
- **Classic I/O**: byte streams (`InputStream`/`OutputStream`) and character streams (`Reader`/`Writer`), buffered wrappers (`BufferedReader`, `BufferedWriter`), `PrintWriter`. Always close with try-with-resources.
- **Charset**: be explicit – `StandardCharsets.UTF_8`.
- **Serialization**: `implements Serializable`, `ObjectOutputStream`; `transient` skips a field; `serialVersionUID` versions the class. Java serialization is fragile and a **security risk** – prefer JSON (Jackson/Gson) for real apps; never deserialize untrusted data.
- **`Properties`** and **`Scanner`** for config/text parsing.
- **`System.in/out/err`** are standard streams.

## Practical
`FilesDemo.java` (read/write/walk in a temp dir), `BufferedIO.java` (classic streams), `SerializationDemo.java`, `CsvReport.java` (parse a CSV and summarise).

## Exercises
1. Count lines, words and characters in a text file.
2. Copy a directory tree.
3. Parse a CSV of students and write the top scorers to a new file.

## Quiz
1. Why try-with-resources for streams? *(guaranteed close, even on exceptions)*
2. What does `transient` do? *(excludes the field from serialization)*

## Summary
Use `Files` + `Path`, specify UTF-8, close resources, avoid Java serialization for untrusted/long-lived data.
