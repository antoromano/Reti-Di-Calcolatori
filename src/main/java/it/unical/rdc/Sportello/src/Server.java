import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Server {
    private static int NP = 1;
    private static int pass4 = 1111;
    private static Lock lock = new ReentrantLock();
    private static Map<String,Integer> categorie;
    private static ArrayList<String> prenotazioni;
    private static int port1 = 3000;
    private static int port2 = 4000;
    private static int port3 = 5000;
    private static String mHost = "230.0.0.1";
    public Server(){
        categorie = Collections.synchronizedMap(new HashMap<String,Integer>());
        categorie.put("fiscale", 0);
        categorie.put("scuola", 0);
        categorie.put("catasto", 0);
        categorie.put("sociale", 0);
        prenotazioni = new ArrayList<String>();
    }
    public static void main(String[]args){
        Server s = new Server();
        s.new PrenotazioneHandler().start();
        try {
            ServerSocket server = new ServerSocket(port1);
            while(true){
                Socket socket = server.accept();
                s.new RichiestaHandler(socket).start();
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    class RichiestaHandler extends Thread{
        Socket socket;
        Calendar orarioR;
        String richiesta;
        String prenotazione;
        BufferedReader in;
        PrintWriter out;
        public RichiestaHandler(Socket s){
            try{
            socket = s;
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream());
            }catch(Exception e){}
        }
        public void run(){
            riceviRichiesta();
            if(orario()){
                processaRichiesta();
            }else{
                rifiutaRichiesta();
            }
        }
        public void riceviRichiesta(){
            try {
                richiesta= in.readLine();
                orarioR = Calendar.getInstance();
            } catch (Exception e) {
            }
        }
        public boolean orario(){
            if(orarioR.getTime().getHours()>8 && orarioR.getTime().getHours()<9 ){
                return true;
            }
            return false;
        }
        public void rifiutaRichiesta(){
            try {
                out.println("RR");
                out.close();
                socket.close();
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
        public void processaRichiesta(){
            if(categorie.get(richiesta)>=20){
                rifiutaRichiesta();
            }else{
                categorie.put(richiesta, categorie.get(richiesta)+1);
                try {
                    lock.lock();
                    prenotazione = "#"+NP+"@"+ pass4+pass4+pass4+pass4;
                    prenotazioni.add(prenotazione);
                    NP++;
                    pass4++;
                    lock.unlock();
                    out.println(prenotazione);
                } catch (Exception e) {
                    // TODO: handle exception
                }
            }
        }
    }

    class PrenotazioneHandler extends Thread{
        public PrenotazioneHandler(){

        }
        public void run(){
            while(true){
                if(orario()){
                    for(String pre : )
                }
            }
        }
    }
}
