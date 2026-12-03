import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Stream;

public class FilesDemo {
    public static void main(String[] args) throws IOException {
        Path dir = Files.createTempDirectory("java-learning");
        Path file = dir.resolve("notes.txt");

        Files.writeString(file, "line one\nline two\n");
        Files.writeString(file, "line three\n", StandardOpenOption.APPEND);

        System.out.println(Files.readString(file));
        List<String> lines = Files.readAllLines(file);
        System.out.println(lines.size() + " lines, size=" + Files.size(file) + " bytes");

        try (Stream<String> s = Files.lines(file)) {                 // lazy; close it
            s.filter(l -> l.contains("t")).forEach(System.out::println);
        }

        Files.copy(file, dir.resolve("copy.txt"));
        Files.createDirectories(dir.resolve("sub/deep"));
        try (Stream<Path> walk = Files.walk(dir)) {
            walk.skip(1).forEach(p -> System.out.println(dir.relativize(p) + (Files.isDirectory(p) ? "/" : "")));
        }
        System.out.println("exists? " + Files.exists(file));

        // cleanup
        try (Stream<Path> walk = Files.walk(dir)) {
            walk.sorted(java.util.Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
        }
    }
}
