public class DeadlockDemo {
    static final Object A = new Object(), B = new Object();

    // Deadlock-prone version would lock A then B in one thread and B then A in another.
    // Fix: ALWAYS acquire locks in the same global order.
    static void transfer(String who) {
        synchronized (A) {
            synchronized (B) {
                System.out.println(who + " holds A and B");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> transfer("t1"));
        Thread t2 = new Thread(() -> transfer("t2"));
        t1.start(); t2.start();
        t1.join(); t2.join();
        System.out.println("no deadlock thanks to consistent lock ordering");
    }
}
