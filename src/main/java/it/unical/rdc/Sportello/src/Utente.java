import java.io.*;
import java.net.*;
import java.util.Random;

public class Utente extends Thread{
    String richiesta;
    String prenotazione;
    static int port1 = 3000;
    static int port2 = 4000;
    static int port3 = 5000;
    static String host1 = "servizi.unica.it";
    static String host2 = "230.0.0.1";
    private static String[] categorie = {"fiscale","catasto","sociale","scuola"};
    public Utente(){
        richiesta = categorie[new Random().nextInt(4)];
    }
    public void run(){
        inviaRichiesta();
        if(verifica()){
            listaAttesa();
        }
    }
    public void inviaRichiesta(){
        try {
            Socket socket = new Socket(InetAddress.getByName(host1), port1);
            PrintWriter out = new PrintWriter(socket.getOutputStream());
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out.println(richiesta);
            prenotazione = in.readLine();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    public boolean verifica(){
        if(prenotazione=="RR" || prenotazione.equals(null)){
            return false;
        }
        return true;
    }
    public void listaAttesa(){
        try {
            MulticastSocket msocket = new MulticastSocket();
            byte[] buffer = new byte[512];
            InetAddress ip = InetAddress.getByName(host2);
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            while(true){
                msocket.receive(packet);
                String line = new String(packet.getData());
                if(line == prenotazione.substring(1, prenotazione.indexOf("@"))){
                    Socket socket = new Socket(InetAddress.getByName(host1),port2);
                    PrintWriter out = new PrintWriter(socket.getOutputStream());
                    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    out.println(prenotazione.substring(prenotazione.indexOf("@")+1));
                    String link = in.readLine();
                    break;
                }
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    public static void main(String[] args) {
        while(true){
            Utente u = new Utente();
            u.run();
        }
    }
}
