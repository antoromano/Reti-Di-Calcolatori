import java.io.*;
import java.net.*;
import java.util.*;

public class CentroScommesse {
    private Accettatore accepter;
    private Negatore negator;

    private int limite;
    private ArrayList<Scommessa> scommesse;
    private int porta;
    private static Random random;
    private int id = 0;

    public CentroScommesse(int port,int lim){
        limite = lim;
        accepter= new Accettatore(porta);
        accepter.start();
        this.porta=port;
        scommesse = new ArrayList<>();
    }
    public void accettaScommesse(){
        try {
            accepter.join();//blocca su questo metodo finchè il thread accepter non ha terminato
        } catch (Exception e) {}
    }
    public void rifiutaScommesse(){
        negator= new Negatore(porta);
        negator.start();
    }
    public void resetServer(){negator.reset();}

    public ArrayList<Scommessa> controllaVincitori(int cavalloV){
        ArrayList<Scommessa> vincitori = new ArrayList<Scommessa>();
        for (Scommessa scommessa : scommesse) {
            if (scommessa.getCavallo() == cavalloV) {
                vincitori.add(scommessa);
            }
        }
        return vincitori;
    }
    public void comunicaVincitori(ArrayList<Scommessa> elenco,InetAddress ip,int porta){
        try {
            MulticastSocket socket = new MulticastSocket();
            String m = "";
            byte[] buffer = new byte[256];
            for(int i = 0;i<elenco.size();i++){
                m += elenco.get(i).getScommettitore() + " " + elenco.get(i).getPuntata()+"/n";
            }
            buffer = m.getBytes();
            DatagramPacket pk = new DatagramPacket(buffer, buffer.length,ip,porta);
            socket.send(pk);
            socket.close();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public static void main(String[] args) {
        try {
            //Calendar limite = Calendar.getInstance();
            //limite.add(Calendar.SECOND,10);
            CentroScommesse server = new CentroScommesse(8001, 30000);
            System.out.println("SCOMMESSE APERTE");
            server.accettaScommesse();//la join blocca qui finchè non finisce il tim
            for(Scommessa s : server.scommesse){System.out.println(s);}
            server.rifiutaScommesse();//scaduto il time istanza e fa partire il negatore
            int vincente = random.nextInt(1,13);
            System.out.println("CAVALLO VINCENTE n'" + vincente );

            ArrayList<Scommessa> elencoVincitori = server.controllaVincitori(vincente);
            InetAddress multiAddress= InetAddress.getByName("230.0.0.1");
            server.comunicaVincitori(elencoVincitori, multiAddress, 8002);
            server.resetServer();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }


    //classi accessiorie
    class Accettatore extends Thread{
        private int porta;
        private ServerSocket server;
        private boolean accept;
        public Accettatore(int port){
            this.porta = port;
            try {
                server= new ServerSocket(porta);
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            accept=true;
        }
        @Override
        public void run(){
            while(accept){
                try {
                    server.setSoTimeout(limite);
                    Socket s = server.accept();
                    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                    PrintWriter out = new PrintWriter(s.getOutputStream(),true);
                    String line = in.readLine();
                    int pos = line.indexOf(" ");
                    int cavallo = Integer.parseInt(line.substring(0,pos));
                    long valore = Long.parseLong(line.substring(pos+1));

                    InetAddress k = server.getInetAddress();
                    id++;
                    Scommessa s1 = new Scommessa(id,cavallo, valore, k);
                    scommesse.add(s1);
                    out.println("SCOMMESSA ACCETTATA");
                    System.out.println("SCOMMESSA ACCETTATA: id:" +s1.getId()+", cavallo/puntata:"+cavallo+"/"+valore);
                    s.close();
                    out.close();
                } catch (SocketTimeoutException e) {
                    accept=false;
                    System.out.println("TEMPO SCOMMESSE FINITO");
                } catch (Exception e){}
                try {
                    server.close();
                } catch (Exception e) {
                    // TODO: handle exception
                }
            }//while
        }//run
    }


    class Negatore extends Thread{
        private int porta;
        private ServerSocket server;
        private boolean closed;
        public Negatore(int port){
            try{
                porta=port;
                server=new ServerSocket(port);
                closed=true;
            } catch (IOException ioe){ System.out.println(ioe);}
        }
        public void reset(){closed=false;}
        public void run(){
            try {
                while(closed){
                    Socket s = server.accept();
                    PrintWriter out = new PrintWriter(s.getOutputStream());
                    System.out.println("SCOMMESSE CHIUSE");
                    out.println("SCOMMESSE CHIUSE");
                    s.close();out.close();
                    System.out.println("SCOMMESSA RIFIUTATA");
                }
            } catch (Exception e) {
                // TODO: handle exception
            }
            try {
                server.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
}
