import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    private Map<String,Misura> listaMisurazioni;
    public static void main(String[] args) {
        
    }
    public Server(){
        listaMisurazioni = Collections.synchronizedMap(new HashMap<String,Misura>());
    }
    class ClientHandler extends Thread{
        Socket socket;
        String line;
        public ClientHandler(Socket socket){
            this.socket=socket;
        }
        public void run(){
            riceviID();
            inviaMisura();
        }
        public void riceviID(){
            try {
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                line = in.readLine();
            } catch (Exception e) {}
        }
        public void inviaMisura(){
            try {
                Misura m = listaMisurazioni.get(line);
                ObjectOutputStream  out = new ObjectOutputStream(socket.getOutputStream());
                out.writeObject(m);
            } catch (Exception e) {}
        }

    }
    class MisuraHandler extends Thread{
        public MisuraHandler(){

        }
        public void run(){
            try {
                DatagramSocket socket = new DatagramSocket();
                while(true){
                    byte[] buffer = new byte[1024];
                    DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                    socket.receive(packet);

                    ByteArrayInputStream bin = new ByteArrayInputStream(packet.getData(),0,packet.getLength());
                    ObjectInputStream in = new ObjectInputStream(bin);
                    Misura m = (Misura) in.readObject();
                    listaMisurazioni.put(m.getIDS(), m);
                }
            } catch (Exception e) {}
        }
    }
    class SensoriHandler extends Thread{

    }
}
