import java.io.*;
import java.net.*;
public class ReceiveObject {
    public static void main(String[]args){
        try{
            Socket socket = new Socket("localhost",3575);
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
            String welcome = (String)in.readObject();
            System.out.println(welcome);
            Oggetto oggetto =(Oggetto) in.readObject();
            System.out.println(oggetto.toString());
            socket.close();
        }catch(IOException e){} catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}//client
