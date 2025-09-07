public class Main {
    public static void main(String[] args) {
        Receiveudp r = new Receiveudp();
        Sendudp s = new Sendudp();
        r.start();
        s.start();
    }
}