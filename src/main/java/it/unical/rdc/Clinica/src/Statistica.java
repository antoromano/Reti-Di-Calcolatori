import java.io.Serializable;

public class Statistica implements Serializable{
    private String statistica; //codiceEsame:prenotati,coda
    public Statistica(String c){
        this.statistica=c;
    }
    public String getStatistica() {
        return statistica;
    }
}
