package echo.tcp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class EchoClient {

    public static void main(String[] args) throws Exception {
        String host;
        if (args.length > 0) {
            host = args[0];
        } else {
            host = "localhost";
        }
        int port;
        if (args.length > 1) {
            port = Integer.parseInt(args[1]);
        } else {
            port = 5014;
        }
        String message;
        if (args.length > 2) {
            message = args[2];
        } else {
            message = "Hello Echo!";
        }
        Socket socket = new Socket(host, port);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        System.out.println("Sende: " + message);
        out.println(message);
        String echo = in.readLine();
        System.out.println("Echo empfangen: " + echo);
        socket.close();
    }
}