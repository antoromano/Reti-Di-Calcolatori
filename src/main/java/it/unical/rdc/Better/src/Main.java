import java.io.*;
import java.net.*;

public class Main {
    public static void main(String[] args) throws IOException {
        new ServerA().start();
        for(int i = 0;i<10;i++){
            new ClientA(i).start();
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
            } catch (IOException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
            try {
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
            server.setSoTimeout(10*1000);
            System.out.println("Server : Acceso");
            while(accept){
                Socket socket = server.accept();
                new HandlerA(socket).start();
            }
        }catch(SocketTimeoutException t){System.out.println("Server: TIMEOUT");accept=false;}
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
        System.out.println("Handler : "+line);
        }catch(IOException e){}
    }
}