import java.util.concurrent.atomic.AtomicInteger;

public class RaceCondition {
    static int unsafe = 0;
    static int locked = 0;
    static final AtomicInteger atomic = new AtomicInteger();
    static final Object lock = new Object();
    static final int THREADS = 4, LOOPS = 1_000_000;

    static void runAll(Runnable task) throws InterruptedException {
        Thread[] ts = new Thread[THREADS];
        for (int i = 0; i < THREADS; i++) { ts[i] = new Thread(task); ts[i].start(); }
        for (Thread t : ts) t.join();
    }

    public static void main(String[] args) throws InterruptedException {
        int expected = THREADS * LOOPS;
        System.out.println("expected = " + expected);

        runAll(() -> { for (int i = 0; i < LOOPS; i++) unsafe++; });                       // NOT atomic
        System.out.println("unsafe   = " + unsafe + "  (usually LESS: lost updates; varies per run)");

        runAll(() -> { for (int i = 0; i < LOOPS; i++) synchronized (lock) { locked++; } });
        System.out.println("locked   = " + locked);

        runAll(() -> { for (int i = 0; i < LOOPS; i++) atomic.incrementAndGet(); });
        System.out.println("atomic   = " + atomic.get());
    }
}
