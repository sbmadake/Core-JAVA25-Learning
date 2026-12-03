import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.Locale;

public class DateTimeDemo {
    public static void main(String[] args) {
        LocalDate d = LocalDate.of(2026, 12, 3);
        System.out.println(d + " " + d.getDayOfWeek() + " leap=" + d.isLeapYear());
        System.out.println(d.plusDays(30) + " " + d.minusMonths(1) + " " + d.with(TemporalAdjusters.lastDayOfMonth()));

        LocalDate birth = LocalDate.of(1995, 6, 15);
        Period age = Period.between(birth, d);
        System.out.println("age: " + age.getYears() + "y " + age.getMonths() + "m " + age.getDays() + "d");
        System.out.println("days between: " + ChronoUnit.DAYS.between(birth, d));

        LocalDateTime dt = LocalDateTime.of(2026, 12, 3, 14, 30);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("EEEE, dd MMM yyyy HH:mm", Locale.ENGLISH);
        System.out.println(dt.format(fmt));
        System.out.println(LocalDate.parse("03/12/2026", DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        ZonedDateTime mumbai = ZonedDateTime.of(dt, ZoneId.of("Asia/Kolkata"));
        System.out.println(mumbai + "  ->  NY: " + mumbai.withZoneSameInstant(ZoneId.of("America/New_York")).toLocalDateTime()
            + "  Berlin: " + mumbai.withZoneSameInstant(ZoneId.of("Europe/Berlin")).toLocalDateTime());

        Instant i = mumbai.toInstant();
        System.out.println("UTC instant: " + i);

        Duration dur = Duration.between(LocalTime.of(9, 15), LocalTime.of(17, 45));
        System.out.println(dur + " = " + dur.toMinutes() + " minutes");

        Clock fixed = Clock.fixed(Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC);   // testable time
        System.out.println(LocalDate.now(fixed));

        // Friday the 13ths in 2027
        for (int m = 1; m <= 12; m++) {
            LocalDate x = LocalDate.of(2027, m, 13);
            if (x.getDayOfWeek() == DayOfWeek.FRIDAY) System.out.println("Friday 13th: " + x);
        }
    }
}
