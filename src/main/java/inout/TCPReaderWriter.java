package inout;

import fpinjava.Result;
import tuple.Tuple;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Callable;

public class TCPReaderWriter implements InputOutput {

    private final Socket socket;
    private final AbstractReader reader;
    private final AbstractWriter writer;

    private TCPReaderWriter(Socket socket) throws Exception {
        this.socket = socket;
        this.reader = new AbstractReader(
                new BufferedReader(new InputStreamReader(socket.getInputStream()))
        ) {};
        this.writer = new AbstractWriter(
                new PrintWriter(socket.getOutputStream(), true)
        );
    }
    public static Callable<InputOutput> accept(int localPort) {
        return () -> {
            ServerSocket serverSocket = new ServerSocket(localPort);
            Socket clientSocket = serverSocket.accept();
            serverSocket.close();
            return new TCPReaderWriter(clientSocket);
        };
    }
    public static Callable<InputOutput> acceptWC(ServerSocket serverSocket) {
        return () -> {
            Socket clientSocket = serverSocket.accept();
            return new TCPReaderWriter(clientSocket);
        };
    }




    public static Callable<InputOutput> connectTo(String remoteHost, int remotePort) {
        return () -> {
            Socket socket = new Socket(remoteHost, remotePort);
            return new TCPReaderWriter(socket);
        };
    }
    @Override
    public Result<Tuple<String, Input>> readLine() {
        return reader.readLine();
    }

    @Override
    public void shutdownInput() {
        try {
            socket.shutdownInput();
        } catch (Exception e) {
        }
    }
    @Override
    public void print(String s) {
        writer.print(s);
    }
    @Override
    public void printline(String s) {
        writer.println(s);
    }
    @Override
    public void shutdownOutput() {
        try {
            writer.writer.flush();
            socket.shutdownOutput();
        } catch (Exception e) {
        }
    }

}