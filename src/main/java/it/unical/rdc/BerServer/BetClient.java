package BerServer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.Socket;

public class BetClient {
    private int serverPort;
    private int myPort;
    private InetAddress groupAddress;
    private InetAddress serverAddress;
    private Socket s;

    public BetClient(InetAddress ga,InetAddress sa, int sp, int mp){ 
        this.serverPort=sp;this.myPort=mp;this.groupAddress=ga;this.serverAddress=sa;
        try {
            s = new Socket(serverAddress,serverPort);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }//costruttore

    public boolean placeBet(int nCavallo,long puntata){
        String r = "";
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(),true);
            String bet = nCavallo+" "+puntata;
            out.println(bet); //invia scommessa
            r = in.readLine(); //riceve risposta dal server
        } catch (Exception e) {
            // TODO: handle exception
        }
        return r.equals("Scommessa Accettata");
    }//metodo che piazza la scommessa e ritorna un boolean che true se è stata piazzata con successo

    public void riceviElencoVincitori(){
        try {
            MulticastSocket socket = new MulticastSocket(myPort);
            socket.joinGroup(groupAddress);
            byte[] b = new byte[256];
            DatagramPacket packet = new DatagramPacket(b, b.length); //due parametri perchè ricevo
            socket.receive(packet);//bloccante, aspetta finchè non riceve i risultati
            String elenco = new String(packet.getData());
            System.out.println("Vincitori:" + elenco);
            socket.close();
            } catch (Exception e) {
            // TODO: handle exception
        }
    }
    public static void main(String[] args) {
        int serverPort = 8001;
        int myPort = 8002;
        try {
            InetAddress group = InetAddress.getByName("230.0.0.1");
            InetAddress server = InetAddress.getByName("127.0.0.1");
            BetClient client = new BetClient(group, server, serverPort, myPort);
            int cavallo = ((int)(Math.random()*12))+1;
            int cifra = ((int)(Math.random()*100))+1;
            if(client.placeBet(cavallo, cifra)) client.riceviElencoVincitori();

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
