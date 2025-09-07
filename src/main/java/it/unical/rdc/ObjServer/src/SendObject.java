import java.io.*;
import java.net.*;

public class SendObject {
    public static void main(String[]args){
        try{
            ServerSocket server = new ServerSocket(3575);
            Socket client = server.accept();
            ObjectOutputStream out = new ObjectOutputStream(client.getOutputStream());
            out.writeObject("CIAO");
            Oggetto o = new Oggetto(215751,"Antonio");
            out.writeObject(o);
            System.out.println("OGGETTO SPEDITO");
            client.close();
            server.close();
        }catch(IOException e){}
    }
}//server
