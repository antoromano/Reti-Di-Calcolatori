package prova_net;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.*;
public class Socketp {
    Socket socket;
    public Socketp(String host, int port) throws UnknownHostException, IOException{
        socket = new Socket(host, port);
    }
    public Socketp(InetAddress ip,int port) throws IOException{
        socket = new Socket(ip, port);
    }

    public void chiudiSocket() throws IOException{
        socket.close();
    }

    public InputStream getInputStream() throws IOException{
        InputStream r= socket.getInputStream();
        return r;
    }
    public OutputStream getOutputStream() throws IOException{
        OutputStream r= socket.getOutputStream();
        return r;
    }
}
