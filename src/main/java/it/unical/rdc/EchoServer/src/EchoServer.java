import java.io.*;
import java.net.*;

public class EchoServer {
    private static final int port = 8080;

    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(port);
        try {
            System.out.println("STARTED " + server);
            Socket socket = server.accept();
            try {
                System.out.println("CONNECTION con l'host" + socket);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())),true);
                while (true) {
                    String line = in.readLine();
                    if (line.equals("END")) {
                        break;
                    }
                    out.println("Eching:" + line);
                }
            } finally {
                socket.close();
                System.out.println("CLOSING SOCKET");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            server.close();
            System.out.println("CLOSING SERVER");
        }

    }
}
