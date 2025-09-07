import java.io.Serializable;
import java.util.*;

public class Misura implements Serializable{
    private String IDS;
    private double valore;
    private Calendar timestamp;
    public Misura(String ID){
        IDS = ID;
        valore = new Random().nextDouble(10.0);
        timestamp = Calendar.getInstance();
    }
    public String getIDS() {
        return IDS;
    }
    public Calendar getTimestamp() {
        return timestamp;
    }
    public double getValore() {
        return valore;
    }
}
