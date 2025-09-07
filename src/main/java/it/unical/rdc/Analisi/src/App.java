public class App {
    public static void main(String[] args) throws Exception {
        String analisi = "nomeAnalisi#11#22";
        int i = analisi.indexOf("#");
        int j = analisi.indexOf("#",i+1);
        System.out.println(i+""+j);
        int x = Integer.parseInt(analisi.substring(i+1, j));
        int y = Integer.parseInt(analisi.substring(j+1));
        System.out.println(x+" "+y);

    }
}
