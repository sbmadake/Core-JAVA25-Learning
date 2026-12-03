public class Conditions {
    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

    static String grade(int score) {
        if (score >= 90) return "A";
        else if (score >= 75) return "B";
        else if (score >= 50) return "C";
        return "F";
    }

    static String kind(Day d) {
        return switch (d) {
            case SAT, SUN -> "weekend";
            case MON, TUE, WED, THU, FRI -> "weekday";
        };
    }

    static int daysIn(int month, boolean leap) {
        return switch (month) {
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                int d = leap ? 29 : 28;
                yield d;
            }
            default -> 31;
        };
    }

    public static void main(String[] args) {
        System.out.println(grade(82));
        System.out.println(kind(Day.SAT));
        System.out.println(daysIn(2, true));
    }
}
