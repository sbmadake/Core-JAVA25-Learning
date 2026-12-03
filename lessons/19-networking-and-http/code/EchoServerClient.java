import java.io.*;
import java.net.*;

public class EchoServerClient {
    public static void main(String[] args) throws Exception {
        try (ServerSocket server = new ServerSocket(0)) {                 // 0 = any free port
            int port = server.getLocalPort();

            Thread serverThread = Thread.ofVirtual().start(() -> {
                try (Socket s = server.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                     PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
                    String line;
                    while ((line = in.readLine()) != null) out.println("echo: " + line);
                } catch (IOException e) { e.printStackTrace(); }
            });

            try (Socket client = new Socket("localhost", port);
                 PrintWriter out = new PrintWriter(client.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()))) {
                for (String msg : new String[]{"hello", "java", "sockets"}) {
                    out.println(msg);
                    System.out.println(in.readLine());
                }
            }
            serverThread.join();
        }
    }
}
