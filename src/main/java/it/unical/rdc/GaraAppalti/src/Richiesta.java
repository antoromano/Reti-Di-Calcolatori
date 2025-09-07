import java.io.Serializable;

public class Richiesta implements Serializable {
    private String descrizione;
    private int massimo;
    public Richiesta(int m,String d){
        this.descrizione=d;
        this.massimo=m;
    }
    public String getDescrizione() {
        return descrizione;}
    public int getMassimo() {
        return massimo;}
}