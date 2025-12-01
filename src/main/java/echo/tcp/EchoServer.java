package echo.tcp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class EchoServer {

    public static void main(String[] args) throws Exception {
        int port;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        } else {
            port = 5014;
        }
        ServerSocket server = new ServerSocket(port);
        System.out.println("EchoServer läuft auf Port " + port + "...\n");

        while (true) {
            Socket client = server.accept();
            System.out.println("Client verbunden: " + client.getInetAddress());
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);
            String message = in.readLine();
            System.out.println("Empfangen: " + message);
            out.println(message);
            System.out.println("Echo gesendet: " + message + "\n");
            client.close();
        }
    }
}
