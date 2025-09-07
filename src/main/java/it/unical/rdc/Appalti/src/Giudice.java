import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class Giudice {
    private final static int entePort = 2000;
    private final static int multiPort = 3000;
    private final static int offPort = 4000;
    private int n = 10;
    private final static String multiAddress = "230.0.0.1";
    private static ServerSocket server;

    public Giudice(){
        try {
            server = new ServerSocket(2000);
        } catch (IOException e) {
        }
    }

    public static void main(String[] args)throws ClassNotFoundException{
        try {
            Giudice giudice = new Giudice();
            while(true){
                Socket ente = server.accept();
                giudice.new Gara(ente).start();
            }
        }catch (IOException e){}
    }//main

class Gara extends Thread{
    private Socket ente;
    private Richiesta richiesta;
    private String richiestaS;
    private ArrayList<Offerta> listaOfferte;
    private MulticastSocket msocket;
    private InetAddress ip;
    private byte[] buffer;
    public Gara(Socket s){
        this.ente=s;
        try {
            ObjectInputStream in = new ObjectInputStream(ente.getInputStream());
            richiesta = (Richiesta) in.readObject();
            richiestaS = richiesta.getDescrizione()+"-"+richiesta.getMassimo();
            listaOfferte = new ArrayList<Offerta>();
            msocket = new MulticastSocket();
            ip= InetAddress.getByName(multiAddress);
        } catch (ClassNotFoundException | IOException e) {}
    }
    public void run(){
        try{
            inviaMulticast();
            riceviOfferte();
            inviaOffertaV();
        }catch(Exception e){}
    }
    private void inviaMulticast(){
        try{
            buffer = richiestaS.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length,ip,multiPort);
            msocket.send(packet);
        }catch(Exception e){}
    }
    private void riceviOfferte(){
        boolean accept = true;
        try{
            ServerSocket server = new ServerSocket(offPort);
            server.setSoTimeout(60*1000);
            while(accept){
                Socket socket = server.accept();
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
                Offerta o = (Offerta) in.readObject();
                listaOfferte.add(o);
            }
        }catch(SocketTimeoutException t){accept = false;} 
        catch (Exception e) {}
    }
    private void inviaOffertaV(){
        try{
            Offerta vincente = null;
            int somma = Integer.MAX_VALUE;
            String idV = "";
            for(Offerta o : listaOfferte){
                if(o.getOfferta()<somma){
                    somma = o.getOfferta();
                    idV = o.getid();
                }
            }
            vincente = new Offerta(idV, somma);
        
            ObjectOutputStream out = new ObjectOutputStream(ente.getOutputStream());
            out.writeObject(vincente);
            String line = vincente.getid()+"-"+vincente.getOfferta();
            buffer = line.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer,buffer.length,ip,multiPort);
            msocket.send(packet);
        }catch(Exception e){}
    }
}

}//GIUDICE