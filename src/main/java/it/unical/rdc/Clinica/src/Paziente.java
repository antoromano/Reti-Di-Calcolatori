
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;
import java.util.Random;
public class Paziente extends Thread{
    private int id;
    private Esame esame;
    private String prenotazione;
    private Socket socket;
    private final static int port = 2000;
    private final static int dport = 4000;
    private final static String hostServer = "clinica.unical.it";
    private InetAddress ip;
    public Paziente(){
        try{
        ip = InetAddress.getByName(hostServer);
        socket = new Socket(ip,port);
        }catch(Exception e){}
    }
    public void run(){
        inviaRichiesta();
        ricevePrenotazione();
    }
    public void inviaRichiesta(){
        esame = new Esame(new Random().nextInt(10));
        try{
        PrintWriter out = new PrintWriter(socket.getOutputStream());
        String line = esame.getCodice();
        out.println(line);
        }catch(Exception e){}
    }
    public void ricevePrenotazione(){
        try{
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String line = in.readLine();
            if(line.equals("SNA")){
                System.out.println("PRENOTAZIONE FUORI ORARIO");
                socket.close();
            }
            else{
                prenotazione = line;
                System.out.println("PRENOTAZIONE EFFETTUATA");
            }
            in.close();
        }catch(Exception e){}
    }
    public void disdiciPrenotazione(){
        try{
            Socket dSocket = new Socket(ip, dport);
            PrintWriter out = new PrintWriter(dSocket.getOutputStream());
            int i = prenotazione.indexOf(":");
            String line = prenotazione.substring(i+1);
            out.println(line);
            System.out.println("PRENOTAZIONE DISDETTA");
            out.close();
            dSocket.close();
        }catch(Exception e){}
    }
}
