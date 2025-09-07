import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;

public class Server{
    private String hostDirezione = "direzione.unical.it";
    private String hostname;
    private boolean attivo;
    private static final int port = 2000;
    private static final int disdport = 4000;
    private static final int dirport = 5000;
    private ArrayList<Esame> listaEsami;
    private static int nPrenotazioni;
    private static int nCoda;
    public Server(String hostname){
        this.hostname=hostname;
        this.attivo = true;
        listaEsami =  new ArrayList<Esame>();
        for(int i = 0;i<10;i++){
            listaEsami.add(new Esame(i));
        }
        nPrenotazioni = 0;
        nCoda = 0;
    }
    public static void main(String[] args) {
        Server s = new Server("clinica.unical.it");
        try{
            ServerSocket server = new ServerSocket(port);
            Date data = new Date();
            Calendar calendar = GregorianCalendar.getInstance();
            calendar.setTime(data);
            while(s.attivo){
                Socket socket = server.accept();
                int hour = calendar.get(Calendar.HOUR_OF_DAY);
                if(hour>=8 && hour<=12){
                    socket.setSoTimeout(60*1000*60);
                    Gestore g = s.new Gestore(socket);
                    g.start();
                }else{
                    GestoreRif gf = s.new GestoreRif(socket);
                    gf.start();
                }
                
            }
        }catch(Exception e){}
    }
    
    class Gestore extends Thread{
        private Socket socket;
        private String richiesta;
        private String prenotazione;
        private boolean accept;
        Lock lock; Condition attesa;
        public Gestore(Socket socket){
            this.socket = socket;
            lock = new ReentrantLock();
            attesa = lock.newCondition();
        }
        public void run(){
            riceviRichiesta();
        }
        public void riceviRichiesta(){
            try{
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                richiesta = in.readLine();
                for(Esame e : listaEsami){
                    if(richiesta.equals(e.getCodice())){
                        if(e.verifyMed()){
                            inviaPrenotazione(e);
                        }else{
                            attesa(e);
                        }
                    }
                }
            }catch(Exception e){}
        }
        public void inviaPrenotazione(Esame e){
            lock.lock();
            try{
                PrintWriter out = new PrintWriter(socket.getOutputStream());
                prenotazione = e.getCodice()+":"+nPrenotazioni+e.addPaziente();
                nPrenotazioni++;
                out.println(prenotazione);
                out.close();
            }catch(Exception ex){}
            finally{lock.unlock();}
        }
        public void attesa(Esame e){
            nCoda++;
            try{
                accept = true;
                socket.setSoTimeout(60*1000*60);//un ora di timeout
                while(accept){
                    if(e.verifyMed()){
                        inviaPrenotazione(e);
                    }
                }
            }
            catch(SocketException e1) {
                accept=false;
            }
        }
    }
    class GestoreRif extends Thread{
        private Socket socket;
        public GestoreRif(Socket socket){
            this.socket = socket;
        }
        public void run(){

        }
    }
}
