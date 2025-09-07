package prova_net;
import java.net.*;
public class IndirizzoIP {
	String LocalHost;
    String LocalIP;
    public IndirizzoIP(){
        try{
        InetAddress lh = InetAddress.getLocalHost();
        this.LocalHost=lh.getHostName();
        this.LocalIP=lh.getHostAddress();
        System.out.println("My name "+lh.getHostName());
        System.out.println("My IP "+lh.getHostAddress());
        }catch(UnknownHostException ex){}
    }

    public String RemoteAddress(String hostName){
        try {
            InetAddress m = InetAddress.getByName(hostName);
            String r = m.getHostAddress();
            return r;
        } catch (Exception e) {
            return "";
        }
    }
    
}
