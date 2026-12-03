import java.io.IOException;
import java.nio.file.*;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.*;

public class LibraryApp {
    // ---- domain model ----
    enum Genre { FICTION, SCIENCE, HISTORY, TECH }
    record Book(String id, String title, String author, Genre genre) {}
    record Member(String id, String name) {}
    record Loan(Book book, Member member, LocalDate borrowedOn, LocalDate dueOn) {
        boolean isOverdue(LocalDate today) { return today.isAfter(dueOn); }
    }

    // ---- business-rule exceptions ----
    static class LibraryException extends RuntimeException {
        LibraryException(String m) { super(m); }
    }
    static class BookUnavailableException extends LibraryException {
        BookUnavailableException(Book b) { super("Book already borrowed: " + b.title()); }
    }
    static class LimitExceededException extends LibraryException {
        LimitExceededException(Member m) { super(m.name() + " reached the limit of " + Library.MAX_BOOKS + " books"); }
    }

    // ---- service ----
    static class Library {
        static final int MAX_BOOKS = 3, LOAN_DAYS = 14;
        static final double FEE_PER_DAY = 5.0;

        private final Map<String, Book> books = new LinkedHashMap<>();
        private final Map<String, Member> members = new HashMap<>();
        private final List<Loan> loans = new ArrayList<>();
        private final Clock clock;

        Library(Clock clock) { this.clock = clock; }
        LocalDate today() { return LocalDate.now(clock); }

        void addBook(Book b) { books.put(b.id(), b); }
        void addMember(Member m) { members.put(m.id(), m); }

        Loan borrow(String bookId, String memberId) {
            Book book = Optional.ofNullable(books.get(bookId)).orElseThrow(() -> new LibraryException("No such book " + bookId));
            Member member = Optional.ofNullable(members.get(memberId)).orElseThrow(() -> new LibraryException("No such member " + memberId));
            if (loans.stream().anyMatch(l -> l.book().equals(book))) throw new BookUnavailableException(book);
            long held = loans.stream().filter(l -> l.member().equals(member)).count();
            if (held >= MAX_BOOKS) throw new LimitExceededException(member);
            Loan loan = new Loan(book, member, today(), today().plusDays(LOAN_DAYS));
            loans.add(loan);
            return loan;
        }

        /** returns the late fee (0 if on time) */
        double giveBack(String bookId) {
            Loan loan = loans.stream().filter(l -> l.book().id().equals(bookId)).findFirst()
                .orElseThrow(() -> new LibraryException("Book is not on loan: " + bookId));
            loans.remove(loan);
            long late = Math.max(0, ChronoUnit.DAYS.between(loan.dueOn(), today()));
            return late * FEE_PER_DAY;
        }

        List<Book> search(String q) {
            String s = q.toLowerCase();
            return books.values().stream()
                .filter(b -> b.title().toLowerCase().contains(s) || b.author().toLowerCase().contains(s)).toList();
        }
        List<Loan> overdue() { return loans.stream().filter(l -> l.isOverdue(today())).toList(); }
        Map<Genre, Long> countByGenre() {
            return books.values().stream().collect(Collectors.groupingBy(Book::genre, () -> new EnumMap<>(Genre.class), Collectors.counting()));
        }

        void saveCatalogue(Path file) throws IOException {
            List<String> lines = books.values().stream()
                .map(b -> String.join(";", b.id(), b.title(), b.author(), b.genre().name())).toList();
            Files.write(file, lines);
        }
        void loadCatalogue(Path file) throws IOException {
            for (String line : Files.readAllLines(file)) {
                String[] p = line.split(";");
                addBook(new Book(p[0], p[1], p[2], Genre.valueOf(p[3])));
            }
        }
        int bookCount() { return books.size(); }
    }

    public static void main(String[] args) throws IOException {
        // fixed clock => deterministic demo; we later move time forward to create overdue loans
        Clock day1 = Clock.fixed(Instant.parse("2026-12-01T09:00:00Z"), ZoneOffset.UTC);
        Library lib = new Library(day1);
        lib.addBook(new Book("B1", "Effective Java", "Joshua Bloch", Genre.TECH));
        lib.addBook(new Book("B2", "A Brief History of Time", "Stephen Hawking", Genre.SCIENCE));
        lib.addBook(new Book("B3", "Sapiens", "Yuval Noah Harari", Genre.HISTORY));
        lib.addBook(new Book("B4", "The Alchemist", "Paulo Coelho", Genre.FICTION));
        lib.addBook(new Book("B5", "Java Concurrency in Practice", "Brian Goetz", Genre.TECH));
        lib.addMember(new Member("M1", "Asha"));
        lib.addMember(new Member("M2", "Ravi"));

        System.out.println("Search 'java': " + lib.search("java").stream().map(Book::title).toList());
        System.out.println("By genre: " + lib.countByGenre());

        lib.borrow("B1", "M1");
        lib.borrow("B2", "M1");
        lib.borrow("B3", "M1");
        try { lib.borrow("B4", "M1"); } catch (LibraryException e) { System.out.println("Rule: " + e.getMessage()); }
        try { lib.borrow("B1", "M2"); } catch (LibraryException e) { System.out.println("Rule: " + e.getMessage()); }
        try { lib.borrow("B9", "M2"); } catch (LibraryException e) { System.out.println("Rule: " + e.getMessage()); }

        // 20 days later => 6 days late
        Library later = new Library(Clock.offset(day1, Duration.ofDays(20)));
        later.books.putAll(lib.books);
        later.members.putAll(lib.members);
        later.loans.addAll(lib.loans);
        System.out.println("Overdue loans: " + later.overdue().stream().map(l -> l.book().title() + " (due " + l.dueOn() + ")").toList());
        System.out.println("Late fee for B1: " + later.giveBack("B1"));

        // persistence round-trip
        Path csv = Files.createTempFile("catalogue", ".csv");
        lib.saveCatalogue(csv);
        Library copy = new Library(day1);
        copy.loadCatalogue(csv);
        System.out.println("Loaded " + copy.bookCount() + " books from " + csv.getFileName());
        Files.delete(csv);
    }
}
