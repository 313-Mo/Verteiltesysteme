package daytime.tcp;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;

public class DaytimeServer {

    public static void main(String[] args) throws Exception {
        int port;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        } else {
            port = 5013;
        }

        ServerSocket server = new ServerSocket(port);
        System.out.println("Server läuft auf Port " + port + "...");
        while (true) {
            Socket client = server.accept();
            System.out.println("Client verbunden: " + client.getInetAddress());
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);
            out.println(LocalDateTime.now());
            client.close();
            System.out.println("Verbindung geschlossen\n");
        }
    }
}
