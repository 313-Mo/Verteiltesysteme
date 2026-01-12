package daytime.actor;

import actor.ActorSystem;
import actor.AskStream;
import actor.Writer;
import stream.Stream;

import java.util.concurrent.Callable;

public class DaytimeClient {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 5000;
        long timeout = 10000;

        if (args.length > 0) {
            host = args[0];
        }
        if (args.length > 1) {
            try {
                port = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                System.err.println("Ungültiger Port: " + args[1]);
                System.exit(1);
            }
        }
        if (args.length > 2) {
            try {
                timeout = Long.parseLong(args[2]);
            } catch (NumberFormatException e) {
                System.err.println("Ungültiges Timeout: " + args[2]);
                System.exit(1);
            }
        }
        try {
            System.out.println("verbindung  " + host + ":" + port);
            Callable<Writer> transceiverCallable = ActorSystem.actorSelection(host, port);
            Writer transceiver = transceiverCallable.call();
            System.out.println("Anfrage wird gesendet ");
            Stream<String> responses = AskStream.ask(transceiver, "time", timeout);
            System.out.println("auf antwort warten...");
            responses.forEach(response -> {
                    System.out.println("Zeit: " + response);
                });

            System.out.println("Fertig");
        } catch (Exception ex) {
            System.err.println("Fehler beim Lesen der Server: " + ex.getMessage());
            ex.printStackTrace();
        }


    }
}
