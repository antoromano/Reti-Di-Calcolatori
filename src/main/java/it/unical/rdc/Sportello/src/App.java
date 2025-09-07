import java.util.Calendar;

public class App {
    public static void main(String[] args) throws Exception {
        Calendar c = Calendar.getInstance();
        System.out.println(c.getTime().getHours());
    }
}
