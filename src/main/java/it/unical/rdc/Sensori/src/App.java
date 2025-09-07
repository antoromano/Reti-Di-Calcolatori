import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Calendar;
import java.util.*;

public class App{
    public static void main(String[] args) throws Exception {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        c2.add(Calendar.YEAR, 1);
        long l1 = c1.getTimeInMillis();
        long l2 = c2.getTimeInMillis();
        System.out.println(l2<l1);
        Map<Client,Misura> mappa = Collections.synchronizedMap(new HashMap<Client,Misura>());
    }
}
