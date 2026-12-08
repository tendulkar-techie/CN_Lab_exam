import java.net.*;
import java.io.*;

class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null)
                    System.out.println("Client: " + msg);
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
        ss.close();
    }
}