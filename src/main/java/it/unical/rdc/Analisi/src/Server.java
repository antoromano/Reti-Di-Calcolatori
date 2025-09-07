import java.util.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;

public class Server {
    private static int portatcp;
    private static int portaudp;
    private static String hostudp;
    private ArrayList<Double> valori;
    private Collection<Double> svalori;
    private int nClient;
    private static ServerSocket server;
    public Server(int p1,int p2,String broad){
        portatcp=p1;
        portaudp=p2;
        hostudp=broad;
        valori = new ArrayList<Double>();
        svalori = Collections.synchronizedCollection(valori);
        nClient=0;
        try {
            server = new ServerSocket(portatcp);
        } catch (IOException e) {
        }
    }
    public static void main(String[] args) {
        Server s = new Server(1111, 4000, "230.0.0.1");
        Broadcaster b = s.new Broadcaster();
        b.start();
        try{
        while(s.nClient<20){
            Socket socket = server.accept();
            s.new ClientHandler(socket).start();
        }
    }catch(Exception e){}
    }
    class Broadcaster extends Thread{
        InetAddress ip ;
        byte[] buffer;
        MulticastSocket socket;
        DatagramPacket packet;
        Double x;
        public Broadcaster(){
            try{
                ip = InetAddress.getByName(hostudp);
                buffer = new byte[1024];
                socket = new MulticastSocket();
                packet = new DatagramPacket(buffer, buffer.length,ip,portaudp);
            }catch(Exception e){}
        }
        public void run(){
            try{
                while(true){
                    calcolaMedia();
                    inviaMedia();
                    Calendar d = Calendar.getInstance();
                    Calendar dd = Calendar.getInstance();
                    dd.add(Calendar.MINUTE, 10);
                    sleep((int)dd.getTimeInMillis()-d.getTimeInMillis());
                }
            }catch(Exception e){}
        }
        private void calcolaMedia(){
            x = 0.0;
            for(Double i : svalori){
                x = x + i;
            }
            x = x/svalori.size();
        }
        private void inviaMedia(){
            try{
                buffer = String.valueOf(x).getBytes();
                socket.send(packet);
            }catch(Exception e){}
        }
    }
    class ClientHandler extends Thread{
        Socket socket;
        String analisi;
        String risposta;
        public ClientHandler(Socket socket){
            this.socket =socket;
            nClient++;
        }
        public void run(){
            try {
                riceviAnalisi();
                processaStringa();
                inviaRisultato();
                nClient--;
            } catch (InterruptedException e) {
            }
        }
        private void riceviAnalisi(){
            try{
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                analisi = in.readLine(); 
            }catch(Exception e){}
        }
        private void processaStringa() throws InterruptedException{
            sleep(new Random().nextInt(10)*1000);
            int i = analisi.indexOf("#");
            int j = analisi.indexOf("#",i+1);
            double x = Double.parseDouble(analisi.substring(i+1, j));
            double y = Double.parseDouble(analisi.substring(j+1));
            risposta = Math.pow(x,2)+","+Math.sqrt(y);
            svalori.add(Math.pow(x, 2));
        }
        private void inviaRisultato(){
            try{
                PrintWriter out = new PrintWriter(socket.getOutputStream());
                out.println(risposta);
            }catch(Exception e){}
        }
    }
}
