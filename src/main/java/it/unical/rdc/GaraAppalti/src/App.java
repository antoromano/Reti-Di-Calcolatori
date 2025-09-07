import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;

public class App {
    private static Socket socket;
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        App app = new App();
        Giudice g = new Giudice();
        while(true){
            Richiesta r = creaRichiesta();
            InviaRichiesta(g,creaRichiesta());
        }
    }
    public static Richiesta creaRichiesta(){
        return null;
    }
    public static void InviaRichiesta(Giudice c,Richiesta r){
        try {
            socket = new Socket(InetAddress.getLocalHost(),2000);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            out.writeObject(r);
            out.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    public App(){
        
    }
}
