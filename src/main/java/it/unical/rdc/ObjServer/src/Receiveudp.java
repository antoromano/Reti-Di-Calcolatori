import java.net.*;
import java.io.*;
public class Receiveudp extends Thread {
    public void run(){
        try {

        DatagramSocket socket = new DatagramSocket(4000);
            while(true){
            byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer,buffer.length);
        socket.receive(packet);

        ByteArrayInputStream bin = new ByteArrayInputStream(packet.getData(),0,packet.getLength());
        ObjectInputStream in = new ObjectInputStream(bin);
        Oggetto m = (Oggetto) in.readObject();
        System.out.println(m.toString());
            }
        } catch (Exception e) {}
    }
}
