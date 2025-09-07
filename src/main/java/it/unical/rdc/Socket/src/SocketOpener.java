import java.io.IOException;
import java.net.Socket;

public class SocketOpener extends Thread {
    private String host;
    private int port;
    private Socket socket;

    public static Socket openSocket(String host,int port,int timeout){
        SocketOpener opener = new SocketOpener(host,port);
        opener.start();
        try{
            opener.join(timeout);
            System.out.println("HAI ATTESO 10 secondi");
        }catch(InterruptedException e){}
        return opener.getSocket();
    }
    public SocketOpener(String host,int port){
        this.host = host;
        this.port = port;
        this.socket = null;
    }
    public Socket getSocket(){return socket;}
    public void run(){
        try{
            socket = new Socket(host,port);
        }catch(IOException e){}
    }


}
