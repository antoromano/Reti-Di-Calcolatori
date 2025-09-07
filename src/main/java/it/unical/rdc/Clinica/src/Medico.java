import java.io.Serializable;

public class Medico implements Serializable{
    
    public Medico(String mat){
        this.matricola=mat;
    }
    private String matricola;
    public String getMatricola(){return matricola;}
}
