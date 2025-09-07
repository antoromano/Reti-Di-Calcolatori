import java.io.Serializable;

public class Richiesta implements Serializable {
    private String opera;
    private int massimo;
    public Richiesta(int m,String d){
        this.opera=d;
        this.massimo=m;
    }
    public String getDescrizione() {
        return opera;}
    public int getMassimo() {
        return massimo;}
}
