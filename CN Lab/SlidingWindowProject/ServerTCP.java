import java.net.*;
import java.io.*;

public class ServerTCP {

    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(3333);

        System.out.println("Server started...");
        System.out.println("Waiting for client...");

        Socket s = ss.accept();

        System.out.println("Client connected!");

        DataInputStream din =
            new DataInputStream(s.getInputStream());

        DataOutputStream dout =
            new DataOutputStream(s.getOutputStream());

        String str = "";

        while (!str.equals("stop")) {

            str = din.readUTF();

            System.out.println("Client says: " + str);

            if (str.equals("stop")) {
                break;
            }

            dout.writeUTF("Received: " + str);
            dout.flush();
        }

        din.close();
        dout.close();
        s.close();
        ss.close();

        System.out.println("Server stopped.");
    }
}
