import java.io.Serializable;

public class Esame implements Serializable{
    private String codiceEsame;
    private Medico m1;
    private int p1;
    private int p2;
    private Medico m2;
    public String getCodice(){return codiceEsame;}
    public boolean verifyMed(){
        if(p1<10 || p2<10){return true;}
        return false;
    }
    public String addPaziente(){
        if(p1<10){
            p1++; return m1.getMatricola();
        }else if(p2<10){
            p2++; return m2.getMatricola();
        }else{
            return null;
        }
    }
    public Esame(int i){
        p1=0;p2=0;
        this.codiceEsame = "ESAME"+ i;
        this.m1 = new Medico(codiceEsame+",1");
        this.m2 = new Medico(codiceEsame+",2");
    }
}
