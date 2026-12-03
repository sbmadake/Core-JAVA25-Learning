import java.util.concurrent.*;

public class CompletableFutureDemo {
    static CompletableFuture<Integer> price(String item, int value, int delayMs) {
        return CompletableFuture.supplyAsync(() -> {
            try { Thread.sleep(delayMs); } catch (InterruptedException e) { throw new RuntimeException(e); }
            return value;
        });
    }

    public static void main(String[] args) {
        var a = price("book", 30, 100);
        var b = price("pen", 5, 50);
        System.out.println("total = " + a.thenCombine(b, Integer::sum).join());

        String result = CompletableFuture.supplyAsync(() -> "user-42")
            .thenApply(String::toUpperCase)
            .thenCompose(id -> CompletableFuture.supplyAsync(() -> "profile of " + id))
            .join();
        System.out.println(result);

        int safe = CompletableFuture.<Integer>supplyAsync(() -> { throw new IllegalStateException("service down"); })
            .exceptionally(ex -> -1)
            .join();
        System.out.println("fallback = " + safe);

        CompletableFuture.allOf(price("x", 1, 30), price("y", 2, 60)).join();
        System.out.println("all done");
    }
}
