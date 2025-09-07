import java.io.*;
import java.net.*;

public class Prova {
    public static void main(String[] args) throws IOException, InterruptedException{
        new ServerA().start();
        avviaClient(10);
    }
    public static void avviaClient(int j) throws InterruptedException{
        for(int i = 0;i<j;i++){
            ClientA c = new ClientA(i);
            c.start();
        }
    }
}
class ClientA extends Thread{
    Socket socket; InetAddress ip;
    int id; int port;
    public ClientA(int id){
        this.id=id;
        try{
        ip = InetAddress.getLocalHost();
        port = 8080;
        socket = new Socket(ip, port);
        }catch(IOException e){}
    }
    public void run(){
            try (PrintWriter out = new PrintWriter(socket.getOutputStream(),true)) {
                out.println("Client : "+id);
                out.close();
                socket.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
    }
}
class ServerA extends Thread{
    ServerSocket server;
    InetAddress ip;
    int port;
    boolean accept;
    public ServerA() throws IOException{
        ip = InetAddress.getLocalHost();
        port = 8080;
        server = new ServerSocket(8080);
        accept = true;
    }
    public void run(){
        try{
            System.out.println("Server : Acceso");
            while(accept){
                Socket socket = server.accept();
                new HandlerA(socket).start();
            }
        }catch(SocketTimeoutException t){accept=false;System.out.println("Server: TIMEOUT");}
        catch(IOException e ){}
    }
}
class HandlerA extends Thread{
    Socket socket;
    public HandlerA(Socket socket){
        this.socket=socket;
    }
    public void run(){
        try{
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String line = (String) in.readLine();
        System.out.println("Handler:" + line);
        }catch(IOException e){}
    }
}
