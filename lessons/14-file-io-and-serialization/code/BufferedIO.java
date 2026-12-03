import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class BufferedIO {
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("buffered", ".txt");

        try (BufferedWriter w = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            for (int i = 1; i <= 3; i++) { w.write("row " + i); w.newLine(); }
        }
        try (BufferedReader r = new BufferedReader(new FileReader(file.toFile(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) System.out.println(line);
        }
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(file))) {
            pw.printf("%s=%d%n", "answer", 42);
        }
        System.out.print(Files.readString(file));
        Files.delete(file);
    }
}
