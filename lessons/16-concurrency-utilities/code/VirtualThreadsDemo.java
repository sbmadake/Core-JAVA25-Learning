import java.time.Duration;
import java.util.concurrent.*;
import java.util.stream.IntStream;

public class VirtualThreadsDemo {
    public static void main(String[] args) throws Exception {
        long start = System.currentTimeMillis();
        try (ExecutorService ex = Executors.newVirtualThreadPerTaskExecutor()) {
            IntStream.range(0, 10_000).forEach(i -> ex.submit(() -> {
                Thread.sleep(Duration.ofMillis(500));      // blocking is cheap on virtual threads
                return i;
            }));
        }                                                   // waits for all tasks
        System.out.println("10,000 sleeping tasks finished in ~" + (System.currentTimeMillis() - start) + " ms");

        Thread vt = Thread.ofVirtual().name("my-virtual").start(() ->
            System.out.println("running in " + Thread.currentThread() + " virtual=" + Thread.currentThread().isVirtual()));
        vt.join();
    }
}
