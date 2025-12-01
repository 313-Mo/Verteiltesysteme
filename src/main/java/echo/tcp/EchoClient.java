package echo.tcp;

import fpinjava.Result;
import inout.InputOutput;
import inout.TCPReaderWriter;
import tuple.Tuple;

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
        InputOutput out = TCPReaderWriter.connectTo(host, port).call();


        System.out.println("Sende: " + message);
        out.printline(message);
        Result<Tuple<String, inout.Input>> result = out.readLine();
        if(result.isSuccess()) {
            System.out.println("Echo empfangen: " + result.successValue().fst);
        }
        out.shutdownOutput();
        out.shutdownInput();
    }
}