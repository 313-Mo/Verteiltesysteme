package daytime.tcp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;


public class DaytimeClient {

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
            port = 5013;
        }
        Socket socket = new Socket(host, port);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        System.out.println("Zeit vom Server: " + in.readLine());
        socket.close();
    }
}

