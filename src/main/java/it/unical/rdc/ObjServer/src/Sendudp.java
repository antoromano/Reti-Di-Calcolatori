import java.net.*;
import java.io.*;
public class Sendudp extends Thread{
    public void run(){
        try {
            DatagramSocket socket = new DatagramSocket();
            while(true){
        
        ByteArrayOutputStream bout = new ByteArrayOutputStream();
        ObjectOutputStream out = new ObjectOutputStream(bout);
        out.writeObject(new Oggetto(1,"1"));
        DatagramPacket packet = new DatagramPacket(bout.toByteArray(),bout.size(), InetAddress.getLocalHost(),4000);
        socket.send(packet);}
        } catch (Exception e) {}
    }
}
