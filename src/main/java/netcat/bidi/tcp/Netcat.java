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

        InputOutput tcpIO;
        if ("-l".equals(args[0])) {
            int localPort = Integer.parseInt(args[1]);
            tcpIO = TCPReaderWriter.accept(localPort).call();
        } else {
            String remoteHost = args[0];
            int remotePort = Integer.parseInt(args[1]);
            tcpIO = TCPReaderWriter.connectTo(remoteHost, remotePort).call();
        }

        Input consoleInput = ConsoleReader.stdin();
        Output consoleOutput = createConsoleOutput();
        Writer socketWriter = new Writer("socket-writer", tcpIO, consoleOutput);
        Writer consoleWriter = new Writer("console-writer", consoleInput, tcpIO);


        socketWriter.start(Result.of(consoleWriter));
        consoleWriter.start(Result.of(socketWriter));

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