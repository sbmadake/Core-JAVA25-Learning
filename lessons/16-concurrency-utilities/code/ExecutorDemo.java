import java.util.*;
import java.util.concurrent.*;

public class ExecutorDemo {
    public static void main(String[] args) throws Exception {
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {     // auto-close (Java 19+)
            List<Callable<Integer>> jobs = new ArrayList<>();
            for (int i = 1; i <= 5; i++) {
                final int n = i;
                jobs.add(() -> { Thread.sleep(50); return n * n; });
            }
            int total = 0;
            for (Future<Integer> f : pool.invokeAll(jobs)) total += f.get();
            System.out.println("sum of squares = " + total);

            Future<String> slow = pool.submit(() -> { Thread.sleep(2000); return "late"; });
            try {
                slow.get(100, TimeUnit.MILLISECONDS);
            } catch (TimeoutException e) {
                slow.cancel(true);
                System.out.println("timed out and cancelled");
            }
        }

        ScheduledExecutorService sch = Executors.newScheduledThreadPool(1);
        CountDownLatch ticks = new CountDownLatch(3);
        sch.scheduleAtFixedRate(() -> { System.out.println("tick"); ticks.countDown(); }, 0, 50, TimeUnit.MILLISECONDS);
        ticks.await();
        sch.shutdownNow();
    }
}
