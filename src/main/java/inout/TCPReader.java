package inout;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Callable;

public class TCPReader extends AbstractReader {

    private final Socket socket;
    private TCPReader(Socket socket) throws Exception {
        super(new BufferedReader(new InputStreamReader(socket.getInputStream())));
        this.socket = socket;
        socket.shutdownOutput();
    }
    public static Callable<Input> accept(int localPort) {
        return () -> {
            ServerSocket serverSocket = new ServerSocket(localPort);
            Socket clientSocket = serverSocket.accept();
            serverSocket.close();
            return new TCPReader(clientSocket);
        };
    }
    public static Callable<Input> connectTo(String remoteHost, int remotePort) {
        return () -> {
            Socket socket = new Socket(remoteHost, remotePort);
            return new TCPReader(socket);
        };
    }
    @Override
    public void shutdownInput() {
        try {
            socket.shutdownInput();
        } catch (Exception e) {
        }
    }
}