package netcat.bidi.tcp;

import actor.Writer;
import fpinjava.Result;
import inout.*;

public class Netcat {

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Verwendung:");
            System.err.println("  Server-Modus: java Netcat -l <lokalport>");
            System.err.println("  Client-Modus: java Netcat <zielserver> <zielport>");
            System.exit(1);
        }

        Input tcpInput;
        Output tcpOutput;

        if ("-l".equals(args[0])) {
            int localPort = Integer.parseInt(args[1]);
            InputOutput  tcpIO = TCPReaderWriter.accept(localPort).call();
            tcpInput = tcpIO;
            tcpOutput = tcpIO;
        } else {
            String remoteHost = args[0];
            int remotePort = Integer.parseInt(args[1]);
           InputOutput tcpIO = TCPReaderWriter.connectTo(remoteHost, remotePort).call();
            tcpInput = tcpIO;
            tcpOutput = tcpIO;
        }

        Input consoleInput = ConsoleReader.stdin();
        Output consoleOutput = createConsoleOutput();
        Writer socketWriter = new Writer("socket-writer", tcpInput, consoleOutput);
        Writer consoleWriter = new Writer("console-writer", consoleInput, tcpOutput);


        socketWriter.start(Result.of(socketWriter));
        consoleWriter.start(Result.of(consoleWriter));

        Thread.currentThread().join();
    }

    private static Output createConsoleOutput() {
        ConsoleWriter cw = ConsoleWriter.stdout();
        return new Output() {
            @Override
            public void print(String s) {
                cw.print(s);
            }

            @Override
            public void printline(String s) {
                cw.println(s);
            }

            @Override
            public void shutdownOutput() {
                cw.shutdownOutput();
            }
        };
    }
}