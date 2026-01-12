package actor;


import fpinjava.Result;
import inout.InputOutput;
import inout.TCPReaderWriter;
import stream.Stream;
import tuple.Tuple;

import java.net.ServerSocket;
import java.util.concurrent.Callable;

public class ActorSystem {
    public static Runnable publish2one(Actor<String> actor, int port) {
        return () -> {
            try {
            InputOutput tcpIO = TCPReaderWriter.accept(port).call();
            Writer transceiver = new Writer("transceiver", tcpIO, tcpIO, true);
            transceiver.start(actor.self());

            } catch (Exception e) {
                throw new RuntimeException("Fehler beim Publizieren auf Port " + port, e);
            }
        };
    }
    public static Runnable publish2multiple(Actor<String> actor, int port) {
        return () -> {
            try {
                ServerSocket socket = new ServerSocket(port);
                System.out.println("Server läuft: " + port + "für mehrere clients...");
                acceptConnections(socket).forEach((a) -> {
                    Writer transceiver = new Writer("transceiver" + a, a, a, true);
                    transceiver.start(actor.self());
                });
            } catch (Exception e) {
                throw new RuntimeException("Fehler beim Publizieren auf Port " + port, e);
            }
        };
    }

    private static Stream<InputOutput> acceptConnections(ServerSocket serverSocket) {
        return Stream.unfold(
                serverSocket,
                ss -> {
                    try {
                        InputOutput tcpIO = TCPReaderWriter.acceptWC(ss).call();
                        return Result.success(new Tuple<>(tcpIO, ss));
                    } catch (Exception e) {
                        return Result.failure(e);
                    }
                }
        );
    }


    public static Callable<Writer> actorSelection(String host, int port) {
        return () -> {
            InputOutput tcpIO = TCPReaderWriter.connectTo(host, port).call();
            return new Writer("transceiver" + tcpIO, tcpIO, tcpIO, true);
        };
    }

}