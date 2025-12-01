package inout;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Callable;


public class TCPWriter extends AbstractWriter implements Output {

    private final Socket socket;

    private TCPWriter(Socket socket) throws Exception {
        super(new PrintWriter(socket.getOutputStream(), true));
        this.socket = socket;
        socket.shutdownInput();
    }

    public static Callable<Output> accept(int localPort) {
        return () -> {
            ServerSocket serverSocket = new ServerSocket(localPort);
            Socket clientSocket = serverSocket.accept();
            serverSocket.close();
            return new TCPWriter(clientSocket);
        };
    }
    public static Callable<Output> connectTo(String remoteHost, int remotePort) {
        return () -> {
            Socket socket = new Socket(remoteHost, remotePort);
            return new TCPWriter(socket);
        };
    }
    @Override
    public void printline(String s) {
        println(s);
    }
    @Override
    public void shutdownOutput() {
        try {
            writer.flush();
            socket.shutdownOutput();
        } catch (Exception e) {
        }
    }
}