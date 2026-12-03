import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class SynchronizersDemo {
    static final ReentrantLock lock = new ReentrantLock();
    static int guarded = 0;

    public static void main(String[] args) throws Exception {
        // CountDownLatch: wait for N workers
        CountDownLatch done = new CountDownLatch(3);
        AtomicInteger finished = new AtomicInteger();
        for (int i = 0; i < 3; i++)
            new Thread(() -> { finished.incrementAndGet(); done.countDown(); }).start();
        done.await();
        System.out.println("workers finished: " + finished.get());

        // Semaphore: limit concurrent access to 2
        Semaphore permits = new Semaphore(2);
        AtomicInteger inside = new AtomicInteger(), maxInside = new AtomicInteger();
        try (ExecutorService pool = Executors.newFixedThreadPool(6)) {
            for (int i = 0; i < 6; i++) pool.submit(() -> {
                try {
                    permits.acquire();
                    int now = inside.incrementAndGet();
                    maxInside.accumulateAndGet(now, Math::max);
                    Thread.sleep(30);
                    inside.decrementAndGet();
                    permits.release();
                } catch (InterruptedException ignored) {}
            });
        }
        System.out.println("max concurrent = " + maxInside.get() + " (limit 2)");

        // ReentrantLock
        Thread[] ts = new Thread[4];
        for (int i = 0; i < ts.length; i++) {
            ts[i] = new Thread(() -> {
                for (int k = 0; k < 10_000; k++) {
                    lock.lock();
                    try { guarded++; } finally { lock.unlock(); }
                }
            });
            ts[i].start();
        }
        for (Thread t : ts) t.join();
        System.out.println("guarded = " + guarded);

        // ConcurrentHashMap + merge is atomic
        ConcurrentHashMap<String, Integer> hits = new ConcurrentHashMap<>();
        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
            for (int i = 0; i < 1000; i++) pool.submit(() -> hits.merge("page", 1, Integer::sum));
        }
        System.out.println("hits = " + hits);
    }
}
