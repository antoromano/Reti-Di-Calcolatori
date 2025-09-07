import java.io.Serializable;

public class Offerta implements Serializable {
    private String id;
    private int importo;
    public Offerta(String id,int o){
        this.id=id;
        this.importo=o;
    }
    public String getid() {
        return id;}
    public int getOfferta() {
        return importo;}
}
