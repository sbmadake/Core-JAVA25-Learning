import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {
    static class Buffer {
        private final Queue<Integer> q = new LinkedList<>();
        private final int capacity = 2;

        synchronized void put(int v) throws InterruptedException {
            while (q.size() == capacity) wait();       // always wait in a loop
            q.add(v);
            notifyAll();
        }
        synchronized int take() throws InterruptedException {
            while (q.isEmpty()) wait();
            int v = q.poll();
            notifyAll();
            return v;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Buffer buf = new Buffer();
        Thread producer = new Thread(() -> {
            try { for (int i = 1; i <= 5; i++) { buf.put(i); System.out.println("produced " + i); } }
            catch (InterruptedException ignored) {}
        });
        Thread consumer = new Thread(() -> {
            try { for (int i = 1; i <= 5; i++) System.out.println("   consumed " + buf.take()); }
            catch (InterruptedException ignored) {}
        });
        producer.start(); consumer.start();
        producer.join(); consumer.join();
    }
}
