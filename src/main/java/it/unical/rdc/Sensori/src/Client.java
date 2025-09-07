import java.io.ObjectInputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Random;

public class Client extends Thread{
    private static int port;
    private static String host;
    private Socket socket;
    public static void main(String[] args) {
        
    }
    public Client(int p,String h){
        port=p; host=h;
        try {
            socket = new Socket(InetAddress.getByName(host), port);
        } catch (Exception e) {
        }
    }
    public void run(){
        try{
            inviaTCP();
            riceviTCP();
        }catch(Exception e){}
    }
    public void inviaTCP(){
        try {
            String id = String.valueOf(new Random().nextInt());
            PrintWriter out = new PrintWriter(socket.getOutputStream());
            out.println(id);
        } catch (Exception e) {
        }
    }
    public void riceviTCP(){
        try {
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
            Misura m = (Misura) in.readObject();
            if(m.getIDS()=="0"){
                System.out.println("SENSORE NON TROVATO");
            }else{
                System.out.println(m.toString());
            }
        } catch (Exception e) {
        }
    }
}
