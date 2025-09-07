import java.io.IOException;
import java.net.*;

public class MulticastClient {
    public static void main(String[]args) throws IOException {
        MulticastSocket socket = null;
        try {
            socket = new MulticastSocket(3575);
            InetAddress group = InetAddress.getByName("230.0.0.1");
            socket.joinGroup(group);
            DatagramPacket packet;
            while (true) {
                byte[] buffer = new byte[256];
                packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                String line = new String(packet.getData());
                System.out.println(line);
            }
        } catch (IOException e) {
            socket.close();
        }
    }
}
