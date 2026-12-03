import java.io.*;

public class SerializationDemo {
    static class User implements Serializable {
        private static final long serialVersionUID = 1L;
        final String name;
        transient String password;          // not serialized
        User(String n, String p) { name = n; password = p; }
        @Override public String toString() { return name + "/" + password; }
    }

    public static void main(String[] args) throws Exception {
        File f = File.createTempFile("user", ".ser");
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(f))) {
            out.writeObject(new User("asha", "secret"));
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            System.out.println("restored: " + in.readObject());   // password is null
        }
        f.delete();
    }
}
