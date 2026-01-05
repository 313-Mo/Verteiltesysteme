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
        long timeout = 5000;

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
            Callable<Writer> transceiverCallable = ActorSystem.actorSelection(host, port);
            Writer transceiver = transceiverCallable.call();
            Stream<String> responses = AskStream.ask(transceiver, "", timeout);
            responses.forEach(response -> {
                System.out.println(response);
            });
        } catch (Exception ex) {
            System.err.println("Fehler beim Lesen der Server: " + ex.getMessage());
            ex.printStackTrace();
        }


    }
}
