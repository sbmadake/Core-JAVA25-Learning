public class CustomException {
    static class InsufficientFundsException extends Exception {          // checked
        private final double shortBy;
        InsufficientFundsException(double shortBy) {
            super("Short by " + shortBy);
            this.shortBy = shortBy;
        }
        double shortBy() { return shortBy; }
    }

    static class DataAccessException extends RuntimeException {          // unchecked
        DataAccessException(String m, Throwable cause) { super(m, cause); }
    }

    static void withdraw(double balance, double amount) throws InsufficientFundsException {
        if (amount > balance) throw new InsufficientFundsException(amount - balance);
    }

    static void load() {
        try {
            Integer.parseInt("not-a-number");
        } catch (NumberFormatException e) {
            throw new DataAccessException("Could not load config", e);   // keep the cause
        }
    }

    public static void main(String[] args) {
        try {
            withdraw(50, 80);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage() + " / " + e.shortBy());
        }
        try {
            load();
        } catch (DataAccessException e) {
            System.out.println(e.getMessage() + " <- caused by " + e.getCause().getClass().getSimpleName());
        }
    }
}
