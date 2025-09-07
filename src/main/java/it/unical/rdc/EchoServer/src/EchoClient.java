import java.net.*;
import java.io.*;
public class EchoClient {
    private static final int port = 8189;
    public static void main(String[]args)throws IOException{
        InetAddress ip = InetAddress.getByName(null);
        Socket socket = new Socket(ip,port);
        try{
            System.out.println("socket: "+ socket);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())),true);
            out.println("HELLO");
            in.read()
            String line = in.readLine();
            System.out.println(line);
            out.println("END");
        }finally{
            System.out.println("CLOSING");
            socket.close();
        }
    }
}
