package actor;

import fpinjava.Result;

import java.util.concurrent.Semaphore;

public class beispiel {
    //private static final Semaphore semaphore = new Semaphore(1);

    public static void main(String... args) throws InterruptedException {
        Actor<Integer> referee =
                new AbstractActor<Integer>("Referee", Actor.Type.SERIAL) {
                    @Override
                    public void onReceive(Integer message, Result<Actor<Integer>> sender) {
                        System.out.println("Game ended after " + message + " shots");
                       // semaphore.release();
                    }
                };
        Actor<Integer> player1 = new Player("Player1", "Ping", referee);
        Actor<Integer> player2 = new Player("Player2", "Pong", referee);
       // semaphore.acquire();
        player1.tell(1, Result.success(player2));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        //semaphore.acquire();

        {
        }
    }
}

/*
Das Programm beendet sich sofort
Ich sehe keine ausgabe und die Nachrichten werden gar nicht bearbetet
Hauptprogramm wartet nicht auf Actor Threads und wird beendet, somit wird auch Actor thread angebrochen


 */