package eseUdp.eseMulticast;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class MulticastTimeClient {
    public static void main(String[]args){
        try {
            MulticastSocket socket = new MulticastSocket(3575);
            InetAddress group = InetAddress.getByName("230.0.0.1");
            socket.joinGroup(group);
            DatagramPacket packet;
            for(int i =0;i<100;i++){
                byte[] b = new byte[256];
                packet = new DatagramPacket(b, b.length);
                socket.receive(packet);
                String received = new String(packet.getData());
                System.out.println(received);
            }
            socket.leaveGroup(group);
            socket.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        
    }
}
