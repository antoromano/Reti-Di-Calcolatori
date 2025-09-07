import java.io.Serializable;

public class Offerta implements Serializable {
    private int idPartecipante;
    private int offerta;
    public Offerta(int id,int o){
        this.idPartecipante=id;
        this.offerta=o;
    }
    public int getid() {
        return idPartecipante;}
    public int getOfferta() {
        return offerta;}
}
