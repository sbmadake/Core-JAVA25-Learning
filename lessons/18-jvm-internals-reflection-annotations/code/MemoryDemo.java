import java.util.ArrayList;
import java.util.List;

public class MemoryDemo {
    public static void main(String[] args) {
        Runtime rt = Runtime.getRuntime();
        System.out.println("processors : " + rt.availableProcessors());
        System.out.println("max heap MB: " + rt.maxMemory() / 1_048_576);
        System.out.println("used MB    : " + (rt.totalMemory() - rt.freeMemory()) / 1_048_576);

        List<byte[]> hold = new ArrayList<>();
        for (int i = 0; i < 20; i++) hold.add(new byte[1_000_000]);      // ~20 MB reachable
        System.out.println("used after allocation MB: " + (rt.totalMemory() - rt.freeMemory()) / 1_048_576);

        hold = null;                                                     // now unreachable
        System.gc();                                                     // only a hint
        System.out.println("used after GC hint MB   : " + (rt.totalMemory() - rt.freeMemory()) / 1_048_576);

        // Stack depth
        try { recurse(1); } catch (StackOverflowError e) { System.out.println("StackOverflowError caught"); }
    }

    static int recurse(int n) { return recurse(n + 1) + 1; }
}
