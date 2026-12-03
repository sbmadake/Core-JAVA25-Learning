import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

public class WeakRefDemo {
    public static void main(String[] args) throws InterruptedException {
        Object strong = new Object();
        WeakReference<Object> weak = new WeakReference<>(strong);
        System.out.println("before: " + (weak.get() != null));
        strong = null;
        for (int i = 0; i < 5 && weak.get() != null; i++) { System.gc(); Thread.sleep(50); }
        System.out.println("after GC, collected: " + (weak.get() == null));

        WeakHashMap<Object, String> cache = new WeakHashMap<>();
        cache.put(new Object(), "entry disappears when key is unreachable");
        for (int i = 0; i < 5 && !cache.isEmpty(); i++) { System.gc(); Thread.sleep(50); }
        System.out.println("cache size: " + cache.size());
    }
}
