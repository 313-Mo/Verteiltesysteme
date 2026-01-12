package netcat.uni.tcp;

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
            Input tcpInput = TCPReader.accept(localPort).call();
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

            Writer serverWriter = new Writer("server-writer", tcpInput, consoleOutput);
            serverWriter.start(serverWriter.self());

        } else {
            String remoteHost = args[0];
            int remotePort = Integer.parseInt(args[1]);
            Input consoleInput = ConsoleReader.stdin();
            Output tcpOutput = TCPWriter.connectTo(remoteHost, remotePort).call();

            Writer clientWriter = new Writer("client-writer", consoleInput, tcpOutput);
            clientWriter.start(clientWriter.self());
        }
        Thread.sleep(Long.MAX_VALUE);
    }
}