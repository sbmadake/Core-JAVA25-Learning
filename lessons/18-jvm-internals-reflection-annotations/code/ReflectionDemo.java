import java.lang.reflect.*;
import java.util.Arrays;

public class ReflectionDemo {
    static class Account {
        private String owner = "asha";
        public int balance = 100;
        public Account() {}
        public Account(String owner) { this.owner = owner; }
        public void deposit(int n) { balance += n; }
        private String secret() { return "hidden:" + owner; }
    }

    public static void main(String[] args) throws Exception {
        Class<?> c = Account.class;
        System.out.println(c.getName() + " / " + c.getSimpleName());
        for (Field f : c.getDeclaredFields()) System.out.println("field  " + Modifier.toString(f.getModifiers()) + " " + f.getType().getSimpleName() + " " + f.getName());
        for (Method m : c.getDeclaredMethods()) System.out.println("method " + m.getName() + Arrays.toString(m.getParameterTypes()));

        Object o = c.getConstructor(String.class).newInstance("ravi");
        c.getMethod("deposit", int.class).invoke(o, 50);
        System.out.println("balance via reflection: " + c.getField("balance").get(o));

        Method secret = c.getDeclaredMethod("secret");
        secret.setAccessible(true);                                      // breaks encapsulation (works inside the same module)
        System.out.println(secret.invoke(o));
    }
}
