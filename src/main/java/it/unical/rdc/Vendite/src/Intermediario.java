import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Intermediario {
    private static int cport = 2345;
    private List<Venditore> venditori;

    public Intermediario(List<Venditore> venditori){
        this.venditori=venditori;
    }
    public List<Venditore> getVenditori(){
        return venditori;
    }
    public static void main(String[]args){
        Intermediario i = new Intermediario(null);
        try{
            ServerSocket server = new ServerSocket(cport);
            while(true){
                Socket socket = server.accept();
                ClientHandler handler = new ClientHandler(socket,i.getVenditori());
                handler.start();
            }
        }catch(IOException e){}
    }


}
class ClientHandler extends Thread{
    Socket socket;
    List<Venditore> venditori;
    List<Risposta> risposte;
    public ClientHandler(Socket socket,List<Venditore> venditori){
        this.socket = socket;
        this.venditori = venditori;
        risposte = new ArrayList<Risposta>();
    }
    public void run(){
        try (ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {
            Richiesta r = (Richiesta) in.readObject();
        
        for(Venditore v : venditori){
            DatagramSocket dsocket = new DatagramSocket();
            byte[] buffer = new byte[1024];
            InetAddress ip = v.getAddress();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length,ip,v.getPort());
            dsocket.setSoTimeout(60*1000);
            dsocket.send(packet);
            VenditoreHandler vHandler = new VenditoreHandler(this,dsocket);
        }
    } catch (ClassNotFoundException | IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    public void aggiungiRisposta(Risposta r){
        risposte.add(r);
    }
}
class VenditoreHandler extends Thread{
    ClientHandler cHandler;
    private static int uport = 6789;
    DatagramSocket dsocket;
    public VenditoreHandler(ClientHandler h,DatagramSocket d){
        this.cHandler=h;this.dsocket=d;
    }
    public void run(){
        
    }
}
