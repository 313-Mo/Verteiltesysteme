package echo.tcp;

import fpinjava.Result;
import inout.Input;
import inout.InputOutput;
import inout.TCPReaderWriter;
import tuple.Tuple;

public class EchoServer {

    public static void main(String[] args) throws Exception {
        int port;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        } else {
            port = 8888;
        }
        System.out.println("EchoServer läuft auf Port " + port + "...\n");

        while (true) {
        InputOutput in = TCPReaderWriter.accept(port).call();
            System.out.println("Client verbunden: ");
            Result<Tuple<String, Input>> result = in.readLine();
            if(result.isSuccess()) {
                String message = result.successValue().fst;
                System.out.println("Empfangen: " + message);
                in.printline(message);
                System.out.println("Echo gesendet: " + message + "\n");


            }
            in.shutdownOutput();
            in.shutdownInput();

        }
    }
}
