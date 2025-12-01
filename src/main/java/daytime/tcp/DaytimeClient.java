package daytime.tcp;

import fpinjava.Result;
import inout.Input;
import inout.TCPReader;
import tuple.Tuple;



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
        Input input = TCPReader.connectTo(host, port).call();
        Result<Tuple<String, Input>> result = input.readLine();
        if(result.isSuccess()) {
            System.out.println("Zeit von dem Server is : " + result.successValue().fst);
        }
        input.shutdownInput();
    }
}

