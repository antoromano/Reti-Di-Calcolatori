import java.net.*;
import java.util.Random;
import java.io.*;
public class Scommettitore {
    private int serverPort;
    private int myPort;
    private InetAddress groupAddress;
    private InetAddress serverAddress;
    private Socket scs;//canale socket tra oggetto locale e server.

    public Scommettitore(InetAddress ga,InetAddress sa, int sp, int mp){
        this.serverPort=sp;this.myPort=mp;this.groupAddress=ga;this.serverAddress=sa;
        try {
            scs = new Socket(serverAddress,serverPort);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }//costruttore

    public boolean piazzaScommessa(int cavallo,int valore){
        String r = "";
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(scs.getInputStream()));
            PrintWriter out = new PrintWriter(scs.getOutputStream(),true);
            String bet = cavallo + " " + valore;
            out.println(bet);//invio scommessa
            r = in.readLine();//attesa. Attendo l'esito del piazzamento.
        } catch (Exception e) {
            // TODO: handle exception
        }
        return r.equals("SCOMMESSA ACCETTATA");
    }

    public void riceviElenco(){
        try {
            MulticastSocket socket = new MulticastSocket(myPort);
            socket.joinGroup(groupAddress);
            byte[] buffer = new byte[256];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);
            String elenco = new String(packet.getData());
        } catch (Exception e) {
            // TODO: handle exception
        }
    }


    public static void main(String[] args) {
        try {
            InetAddress group = InetAddress.getByName("230.0.0.1");
            InetAddress server = InetAddress.getByName("127.0.0.1");
            Scommettitore client = new Scommettitore(group, server, 8001, 8002);
            Random r = new Random();
            int cavallo = r.nextInt(1, 13);
            int cifra = r.nextInt(2,1000);
            System.out.println("PROVO A SCOMMETTERE SUL CAVALLO: "+ cavallo);
            if(client.piazzaScommessa(cavallo, cifra)){
                client.riceviElenco();
            }

        } catch (Exception e) {
            // TODO: handle exception
        }
    }

}