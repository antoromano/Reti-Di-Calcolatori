public class App {
    public static void main(String[] args) throws Exception {
        String analisi = "nomeAnalisi#11#22";
        int i = analisi.indexOf("#");
        int g = analisi.indexOf("#",i+1);
        System.out.println(i+""+g);
        String x = analisi.substring(i+1, g);
        System.out.println(x);
        String y = analisi.substring(g+1);
        System.out.println(y);
    }
}
