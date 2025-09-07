import java.io.*;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.Socket;

public class Client{
    int broadp;
    String broad;
    int serverp;
    String server;
    String analisi;
    String risultato;
    public Client(int p1,int p2,String s,String bc){
        broadp=p1;
        serverp=p2;
        broad=bc;
        server=s;
        analisi = "analisiProva#7#4";
    }
    public static void main(String[] args) {
        Client c = new Client(4000,1111,"analisi.dimes.it","230.0.0.1");
        Broadcaster b = c.new Broadcaster();
        AnalisiHandler a = c.new AnalisiHandler();
        b.start();
        a.start();
    }
    class Broadcaster extends Thread{
        MulticastSocket socket;
        DatagramPacket packet;
        byte[] buffer;
        InetAddress ip;
        public Broadcaster(){
            try{
                socket = new MulticastSocket();
                ip = InetAddress.getByName(broad);
                buffer = new byte[1024];
                socket.joinGroup(ip);
            }catch(Exception e){}
        }
        public void run(){
            try{
                packet = new DatagramPacket(buffer, buffer.length);
                while(true){
                    socket.receive(packet);
                    String line = new String(packet.getData());
                    System.out.println(line);
                }
            }catch(Exception e){}
        }
    }
    class AnalisiHandler extends Thread{
        Socket socket;
        InetAddress ip;
        public AnalisiHandler(){
            try{ip = InetAddress.getByName(server);
                socket = new Socket(ip, serverp);
            }catch(Exception e){}
            
        }
        public void run(){
            try{
                PrintWriter out = new PrintWriter(socket.getOutputStream());
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out.println(analisi);
                risultato = in.readLine();
            }catch(Exception e){}
        }
    }
}
