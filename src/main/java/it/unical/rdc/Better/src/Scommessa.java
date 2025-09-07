import java.net.InetAddress;

public class Scommessa {
    private int id;
    private int cavallo;
    private long puntata;
    private InetAddress scommettitore;

    public Scommessa(int id,int cavallo,long punt,InetAddress scomm){
        this.id = id;
        this.cavallo=cavallo;
        this.puntata=punt;
        this.scommettitore=scomm;
    }
    public int getCavallo() {
        return cavallo;
    }
    public int getId() {
        return id;
    }
    public long getPuntata() {
        return puntata;
    }
    public InetAddress getScommettitore() {
        return scommettitore;
    }
    @Override
    public boolean equals(Object o) {
        if(!(o instanceof Scommessa)){return false;}
        Scommessa n = (Scommessa)o;
        return this.id==n.id;
    }
}
