package netcat.bidi;


import actor.Writer;
import inout.*;

public class Netcat {

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Verwendung:");
            System.err.println("  Server-Modus: java Netcat -l <lokalport>");
            System.err.println("  Client-Modus: java Netcat <zielserver> <zielport>");
            System.exit(1);
        }

        if ("-l".equals(args[0])) {
            int localPort = Integer.parseInt(args[1]);
            InputOutput tcpIO = TCPReaderWriter.accept(localPort).call();Input consoleInput = ConsoleReader.stdin();
            ConsoleWriter consoleWriter = ConsoleWriter.stdout();
            Output consoleOutput = new Output() {
                @Override
                public void print(String s) {
                    consoleWriter.print(s);
                }
                @Override
                public void printline(String s) {
                    consoleWriter.println(s);
                }
                @Override
                public void shutdownOutput() {
                    consoleWriter.shutdownOutput();
                }
            };
            Writer socketWriter = new Writer("server-sock-w", tcpIO, consoleOutput);
            Writer consoleWriterActor = new Writer("server-cons-w", consoleInput, tcpIO);
            socketWriter.start(consoleWriterActor.self());
            consoleWriterActor.start(socketWriter.self());

        } else {
            String remoteHost = args[0];
            int remotePort = Integer.parseInt(args[1]);
            InputOutput tcpIO = TCPReaderWriter.connectTo(remoteHost, remotePort).call();
            Input consoleInput = ConsoleReader.stdin();
            ConsoleWriter consoleWriter = ConsoleWriter.stdout();
            Output consoleOutput = new Output() {
                @Override
                public void print(String s) {
                    consoleWriter.print(s);
                }
                @Override
                public void printline(String s) {
                    consoleWriter.println(s);
                }
                @Override
                public void shutdownOutput() {
                    consoleWriter.shutdownOutput();
                }
            };
            Writer socketWriter = new Writer("client-sock-w", tcpIO, consoleOutput);
            Writer consoleWriterActor = new Writer("client-cons-w", consoleInput, tcpIO);
            socketWriter.start(consoleWriterActor.self());
            consoleWriterActor.start(socketWriter.self());
        }

        Thread.sleep(Long.MAX_VALUE);
    }
}