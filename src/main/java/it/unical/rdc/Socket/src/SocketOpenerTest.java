import java.net.Socket;

public class SocketOpenerTest {
    public static void main(String[]args){
        String host = "www.dimes.unical.it";
        int port = 80;
        int timeout = 300000;
        Socket s = SocketOpener.openSocket(host,port,timeout);
        if(s==null){
            System.out.println("ERRORE");
        }else{
            System.out.println(s);
        }
    }

}
