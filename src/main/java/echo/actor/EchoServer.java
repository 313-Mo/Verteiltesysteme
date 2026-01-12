package echo.actor;

import actor.Actor;
import actor.ActorSystem;

public class EchoServer {
    public static void main(String[] args) {
            int port = 5000;
            if(args.length > 0){
                try {
                    port = Integer.parseInt(args[0]);
                } catch (NumberFormatException e) {
                    System.err.println("Invalid port number: " + args[0]);
                    System.exit(1);
                }
            }
            EchoActor echo = new EchoActor("echo", Actor.Type.SERIAL);
            System.out.println("Startet Echo server on port " + port + "...");
            Runnable server = ActorSystem.publish2multiple(echo, port);
            server.run();
            System.out.println("Server läuft auf den Port" + port);
    }
}
