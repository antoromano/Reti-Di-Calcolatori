package BerServer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedList;

public class BetServer {
    private HashMap<Integer,Bet> scommesse;
    private Calendar limite;//tempo limite
    //due thread per gestire le fasi di accetazione o di rifiuto
    //il thread accepter aspetta fino alla fine del timer, quando scade passa il comando all'altro per far mandare il rifuito al client

    private BetAccepter accepter;
    private BetDenyer denyer;
    private int port;

    public BetServer(int port,Calendar deadline){
        scommesse = new HashMap<Integer,Bet>();
        limite=deadline;
        this.port=port;
        accepter=new BetAccepter(port);
        accepter.start();
    }

    class BetAccepter extends Thread{
        private int port;
        private ServerSocket server;
        private boolean accept;
        public BetAccepter(int p){
            try {
                port=p;
                server = new ServerSocket(port);
                accept=true;
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
        @Override
        public void run() {
            Calendar now = Calendar.getInstance();
            try {
                server.setSoTimeout((int)(limite.getTimeInMillis()-now.getTimeInMillis()));
            } catch (SocketException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
            while(accept){
            try{
            Socket k = server.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(k.getInputStream()));
            PrintWriter out = new PrintWriter(k.getOutputStream(),true);
            String line = in.readLine();
            int pos=line.indexOf(" ");
            int c = Integer.parseInt(line.substring(0,pos));
            long puntata = Long.parseLong(line.substring(pos+1));
            InetAddress ip = k.getInetAddress();
            Bet s = new Bet(c,puntata,ip);
            int key = s.getId();
            scommesse.put(key, s);
            out.println("SCOMMESSA ACCETTATA");
            System.out.println("RICEVUTA SCOMMESSA "+c+puntata);
            out.close();k.close();
            }catch (SocketTimeoutException e) {
                accept=false;
                System.out.println("TEMPO SCOMMESSE FINITO");
            }catch(Exception e){}
        }
            try {
                server.close();
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
    }
    class BetDenyer extends Thread{
        private int port;
        private ServerSocket serv;
        private boolean closed;

        public BetDenyer(int p){
            try {
                port=p;
                serv=new ServerSocket(port);
                closed=true;
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
        public void reset(){closed=false;}
        @Override
        public void run() {
            try {
                while(closed){
                    Socket k = serv.accept();
                    PrintWriter out = new PrintWriter(k.getOutputStream());
                    out.println("SCOMMESSE CHIUSE");
                    out.close();
                    k.close();
                }
            } catch (Exception e) {
            }
        }
    }
    public void accettaScommesse(){
        try {
            accepter.join();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    public void rifiutaScommesse(){
        denyer=new BetDenyer(port);
        denyer.start();
    }
    public void resetServer(){denyer.reset();}
    public LinkedList<Bet> controllaScommesse(int cavalloVincente){
        LinkedList<Bet> elenco = new LinkedList<Bet>();
        for(int i = 0;i<scommesse.size();i++){
            Bet s = scommesse.get(i);
            if(s.equals(new Bet(cavalloVincente,0,null))) elenco.addLast(s);
        }
        return elenco;
    }
}
