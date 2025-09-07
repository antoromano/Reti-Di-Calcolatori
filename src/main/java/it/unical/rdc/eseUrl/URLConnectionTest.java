package eseUrl;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class URLConnectionTest {
    public static void main(String[] args) {
        try {
            URL url = new URL("http://www.w3.org");
            URLConnection connection = url.openConnection();
            connection.connect();

            int n=1;
            String key;
            while((key=connection.getHeaderField(n))!=null){ //stampa tutti i campi dell'intestazione
                String v = connection.getHeaderField(n);
                System.out.println(n); n++;
            }
            //System.out.println : tutti i metodi get dell'oggetto connection

            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String line; n = 1;
            while((line=in.readLine())!=null && n<=10){
                System.out.println(line); n++;
            }
            

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
