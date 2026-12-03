import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class CsvReport {
    record Student(String name, int score) {}

    public static void main(String[] args) throws IOException {
        Path csv = Files.createTempFile("students", ".csv");
        Files.writeString(csv, "name,score\nAsha,91\nBen,72\nCara,85\nDev,64\n");

        List<Student> students;
        try (Stream<String> lines = Files.lines(csv)) {
            students = lines.skip(1)
                .map(l -> l.split(","))
                .map(p -> new Student(p[0], Integer.parseInt(p[1].trim())))
                .toList();
        }
        double avg = students.stream().mapToInt(Student::score).average().orElse(0);
        System.out.printf("average = %.1f%n", avg);
        students.stream().filter(s -> s.score() > avg).forEach(s -> System.out.println("above avg: " + s.name()));
        Files.delete(csv);
    }
}
