import java.net.*;

public class MulticastServer {
    public static void main(String[] args){
        MulticastSocket socket = null;
        try{
            socket = new MulticastSocket(3575);
            int cont = 0;
            while(true){
                byte[] buffer = new byte[256];
                String line = "CIAO"+cont;
                cont++;
                buffer = line.getBytes();
                InetAddress group = InetAddress.getByName("230.0.0.1");
                DatagramPacket packet = new DatagramPacket(buffer,buffer.length,group,3575);
                socket.send(packet);
                System.out.println("BROADCASTING "+line);
                Thread.sleep(10000);
            }
        }catch(Exception e ){socket.close();}
    }
}
