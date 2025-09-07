import java.io.IOException;
import java.net.*;
import java.util.*;

public class IndexServer {
    private Map<File,InetAddress> data;
    private ServerSocket server;
    private DatagramSocket socketudp;
    private final static int portUDP =3000;
    private final static int portTCP = 4000;
    public IndexServer(){
        data = Collections.synchronizedMap(new HashMap<File,InetAddress>());
        
    }
    public void inizia(){
        try{
            server = new ServerSocket(portTCP);
            socketudp=new DatagramSocket(portUDP);
        }catch(IOException e){}
        new GestisciClient().start();
        new GestisciFile().start();
    }
    class GestisciFile extends Thread{
        public void run(){

        }
    }
    class GestisciClient extends Thread{
        public void run(){

        }
    }
}
