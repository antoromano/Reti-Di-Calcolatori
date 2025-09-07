import java.net.*;
import java.util.HashMap;

public class Direzione extends Thread{
    private HashMap<String,int[]> statistiche;
    private DatagramSocket socket;
    public Direzione(){
        statistiche = new HashMap<>();
        try{
        socket = new DatagramSocket();
        }catch(Exception e){}
    }
    public void riceviStat(String line){
        int i = line.indexOf(":");
        int j = line.indexOf(",");
        int[] stat = {Integer.parseInt(line.substring(i+1, j)),Integer.parseInt(line.substring(j+1))};
        statistiche.put(line.substring(0, i), stat);
    }
    public void run(){
        try{
            while(true){
                byte[] buffer = new byte[1024];
                DatagramPacket packet = new DatagramPacket(buffer,buffer.length);
                socket.receive(packet);
                String line = new String(packet.getData());
                riceviStat(line);
            }
        }catch(Exception e){}
        
    }
}
