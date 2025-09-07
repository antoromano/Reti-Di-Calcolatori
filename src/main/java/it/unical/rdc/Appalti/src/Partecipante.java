import java.io.*;
import java.net.*;

public class Partecipante extends Thread{
    private static String multiip = "230.0.0.1";
    private static String giudiceip = "192.0.0.1";
    private static int multiport = 3000;
    private static int giudiceport  = 4000;
    private String id;
    private int budget;
    

    public Partecipante(String id,int budget){this.id=id;this.budget=budget;}

    public void run(){
        try{
            MulticastSocket socket = new MulticastSocket(multiport);
            InetAddress ip = InetAddress.getByName(multiip);
            socket.joinGroup(ip);
            while(true){
                byte[] buffer = new byte[512];
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                String richiesta = new String(packet.getData());
                if(gestisciRichiesta(richiesta)){
                    Offerta o = new Offerta(id,budget);
                    inviaOfferta(o);
                    buffer = new byte[512];
                    socket.receive(packet);
                    String vincente = new String(packet.getData());
                    if(o.getid().equals(vincente)){
                        System.out.println("HO VINTO");
                    }else{System.out.println("HO PERSO");}
                }//se è interessato
            }
        }catch(IOException e){}
    }

    private boolean gestisciRichiesta(String richiesta){
        int i = richiesta.indexOf(",");
        String opera = richiesta.substring(0, i);
        String maxS = richiesta.substring(i+1);
        int max = Integer.valueOf(maxS);
        if(budget>=max){
            budget = budget-max;
            return true;
        }
        return false;
    }
    private void inviaOfferta(Offerta o){
        try{
            Socket socket = new Socket(giudiceip, giudiceport);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            out.writeObject(o);
            out.close();
            socket.close();
        }catch(Exception e){}
    }
    

    public static void main(String[]args) {

    }

}
