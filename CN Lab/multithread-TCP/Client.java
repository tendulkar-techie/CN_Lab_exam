import java.net.*;
import java.io.*;

class Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("127.0.0.1", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null)
                    System.out.println("Server: " + msg);
            } catch (Exception e) {}
        }).start();

        BufferedReader kb = new BufferedReader(
            new InputStreamReader(System.in));

        String msg;
        while ((msg = kb.readLine()) != null) {
            if (msg.equalsIgnoreCase("exit")) break;
            out.println(msg);
        }

        s.close();
    }
}