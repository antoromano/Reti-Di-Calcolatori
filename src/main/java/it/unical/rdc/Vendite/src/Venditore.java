import java.net.InetAddress;
import java.net.UnknownHostException;

public class Venditore {
    public InetAddress getAddress() throws UnknownHostException{
        return InetAddress.getLocalHost();
    }
    public int getPort(){
        return 6789;
    }
}
