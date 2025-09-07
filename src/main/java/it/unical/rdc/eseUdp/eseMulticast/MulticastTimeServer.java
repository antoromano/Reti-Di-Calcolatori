package eseUdp.eseMulticast;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.util.Date;

public class MulticastTimeServer {
    public static void main(String[]args){
        MulticastSocket socket = null;
        try{
            socket = new MulticastSocket(3575);
            while(true){
                byte[] b = new byte[256];
                String ds = new Date().toString();
                b = ds.getBytes();

                InetAddress group = InetAddress.getByName("230.0.0.1");
                DatagramPacket packet = new DatagramPacket(b, b.length,group,3575);
                socket.send(packet);
                System.out.println(ds);
                Thread.sleep(1000);
            }
        }catch(Exception e){socket.close();}
        socket.close();
    }
}
