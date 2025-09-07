import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class App {
    public static void main(String[] args) throws Exception {
        Calendar c1 = GregorianCalendar.getInstance();
        Calendar c2 = GregorianCalendar.getInstance();
        Calendar c3 = GregorianCalendar.getInstance();

        c2.add(Calendar.MINUTE, 1);
        c3.add(Calendar.MINUTE, -1);
        System.out.println(c1.getTime());
        System.out.println(c2.getTime());
        System.out.println(c3.getTime());
        System.out.println((int)(c2.getTimeInMillis()-c1.getTimeInMillis()));
        System.out.println((int)(c2.getTimeInMillis()-c1.getTimeInMillis()));
    }
}
