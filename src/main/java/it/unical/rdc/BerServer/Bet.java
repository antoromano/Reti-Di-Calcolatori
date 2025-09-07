package BerServer;

import java.net.InetAddress;

public class Bet {
    private int id;
    private int cavallo;
    private long puntata;
    private InetAddress scommettitore;
    private static int nextID=0;

    public Bet(int cavallo,long punt,InetAddress scomm){
        this.id=nextID++;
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
    public static int getNextID() {
        return nextID;
    }
    public long getPuntata() {
        return puntata;
    }
    public InetAddress getScommettitore() {
        return scommettitore;
    }
    @Override
    public boolean equals(Object o) {
        if(!(o instanceof Bet)){return false;}
        Bet n = (Bet)o;
        return this.cavallo==n.cavallo;
    }
}
