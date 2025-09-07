import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Sensore extends Thread{
    private static int id=1;
    private String ID;
    private boolean attivo;
    private Misura misura;
    public Sensore(){
        this.ID = String.valueOf(id);
        id++;
        attivo = true;
    }
    public String getID() {
        return ID;
    }
    public boolean getAttivo(){
        return attivo;
    }
    public void setAttivo(){
        attivo = !attivo;
    }
    public Misura getMisura(){
        misura = new Misura(ID);
        return misura;
    }
    public void run(){
        try{
            DatagramSocket socket = new DatagramSocket();
            while(attivo){
                ByteArrayOutputStream bout = new ByteArrayOutputStream();
                ObjectOutputStream out = new ObjectOutputStream(bout);
                out.writeObject(getMisura());
                DatagramPacket packet = new DatagramPacket(bout.toByteArray(),bout.size(),InetAddress.getByName("Server.sensori"),4000);
                socket.send(packet);
                sleep(1000*60*5);
            }
        }catch(Exception e){}
    }
}
