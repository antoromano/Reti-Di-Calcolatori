package eseHttp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class HttpWelcome {
    private static int port = 80;
    private static String HtlmWM(){
        return "<html>/n"+"unical_ingegneriainformatica"+"</html>";
    }

    public static void main(String[]args){
        try {
            ServerSocket server = new ServerSocket(port);
            while(true){
                Socket client = server.accept();
                BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                PrintWriter out = new PrintWriter(client.getOutputStream());
                String request = in.readLine();
                
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
