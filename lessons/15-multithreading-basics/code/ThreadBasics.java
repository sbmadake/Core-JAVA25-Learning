public class ThreadBasics {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println(Thread.currentThread().getName() + " step " + i);
                try { Thread.sleep(50); } catch (InterruptedException e) { return; }
            }
        }, "worker-1");

        System.out.println("state before: " + t1.getState());
        t1.start();
        t1.join();                                    // wait for it to finish
        System.out.println("state after : " + t1.getState());

        Thread sleeper = new Thread(() -> {
            try { Thread.sleep(10_000); }
            catch (InterruptedException e) { System.out.println("interrupted, exiting cleanly"); }
        });
        sleeper.start();
        sleeper.interrupt();
        sleeper.join();
    }
}
