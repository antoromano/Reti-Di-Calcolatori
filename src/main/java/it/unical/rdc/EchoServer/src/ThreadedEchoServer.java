import java.io.*;
import java.net.*;

public class ThreadedEchoServer {
    private static final int port = 8189;
    public static void main(String[]args){
        try {
            ServerSocket server = new ServerSocket(port);
            server.setSoTimeout(10000);
            while (true) {
                Socket socket = server.accept();
                new ThreadedEchoHandler(socket).start();
            }
        } catch(SocketTimeoutException ee){System.out.println("TIMER SCADUTO");}
        catch(IOException e){}
    }
    static class ThreadedEchoHandler extends Thread{
        private Socket incoming;
        public ThreadedEchoHandler(Socket i){
            this.incoming = i;
        }
        public void run(){
            System.out.println(incoming);
            try {
                BufferedReader in = new BufferedReader(new InputStreamReader(incoming.getInputStream()));
                PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(incoming.getOutputStream())), true);
                while(true){
                    String line = in.readLine();
                    if(line.equals("BYE")){break;}
                    out.println("echo: "+line);
                }
            }catch(Exception e){}
            finally {
                try {
                    incoming.close();
                    System.out.println("Socket chiuso");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

    }
}
