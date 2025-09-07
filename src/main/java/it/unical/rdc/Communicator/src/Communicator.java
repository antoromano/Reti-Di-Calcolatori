import java.io.IOException;
import java.net.*;

public class Communicator {
    private static final String IPgroup = "230.0.0.1";
    private static final int multicastPort = 2000;
    private static int socketPort;

    public void sendMC(){
        MulticastSocket socket = null;
        try{
            socket = new MulticastSocket(2000);
            String ip = InetAddress.getLocalHost().getHostAddress();
            ip = ip + "," + String.valueOf(socketPort);
            byte[] buffer = new byte[256];
            buffer = ip.getBytes();
            InetAddress group = InetAddress.getByName(IPgroup);
            DatagramPacket packet = new DatagramPacket(buffer,buffer.length,group,2000);
            socket.send(packet);
        }catch(Exception e){}
    }


    public static void main(String[]args){

    }//main

    public Communicator(){

    }//costruttore

    class SocketListener extends Thread{

    }

    class MulticastListener extends Thread{
        public void run(){
            try {
                MulticastSocket socket = new MulticastSocket(multicastPort);
                InetAddress group = InetAddress.getByName(IPgroup);
                socket.joinGroup(group);
                while(true){
                    byte[] buffer = new byte[256];
                    DatagramPacket packet = new DatagramPacket(buffer,buffer.length);
                    socket.receive(packet);
                    String line = new String(packet.getData());
                    int pos = line.indexOf(",");
                    String ip = line.substring(0,pos);
                    String port = line.substring(pos+1);
                    //estrazione ip+port del messaggio Multicast
                    String lip = InetAddress.getLocalHost().getHostAddress();
                    String line2 = lip + "," + socketPort;
                    //invio con messaggio tcp i propri dati a ip+prot;
                }


            } catch (IOException e) {
                throw new RuntimeException(e);
            }


        }

        public MulticastListener(){

        }


    }


}
