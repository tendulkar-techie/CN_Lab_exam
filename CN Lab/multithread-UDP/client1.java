
import java.net.*;
import java.util.*;

class Client1 {
    public static void main(String[] args) throws Exception {
        DatagramSocket s = new DatagramSocket(5000);
        InetAddress ip = InetAddress.getByName("127.0.0.1");

        new Thread(() -> {
            try {
                while (true) {
                    byte[] b = new byte[1024];
                    DatagramPacket p = new DatagramPacket(b, b.length);
                    s.receive(p);
                    System.out.println("Client2: " +
                        new String(p.getData(), 0, p.getLength()));
                }
            } catch (Exception e) {}
        }).start();

        Scanner sc = new Scanner(System.in);
        while (true) {
            String msg = sc.nextLine();
            if (msg.equalsIgnoreCase("exit")) break;
            byte[] b = msg.getBytes();
            s.send(new DatagramPacket(b, b.length, ip, 5001));
        }
        s.close();
    }
}
