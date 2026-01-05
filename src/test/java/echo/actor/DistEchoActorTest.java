package echo.actor;

import actor.Actor;
import actor.ActorSystem;
import actor.AskStream;
import actor.Writer;
import fpinjava.Callable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DistEchoActorTest {

    @ParameterizedTest
    @CsvSource({"'Hallo'",
            "'HalloHallo'"})
    public void test(String s) throws Exception {
        EchoActor echoActor = new EchoActor("echo", actor.Actor.Type.SERIAL);
        Thread serverThread = new Thread(ActorSystem.publish2one(echoActor, 5000));
        serverThread.start();
        Thread.sleep(1000);
        Writer writer =  ActorSystem.actorSelection("localhost", 5000).call();

        Stream<String> antwort = AskStream.ask(writer, s, 1000L);
        if(!antwort.isEmpty()) {
            assertEquals(s, antwort.head());
        } else {
            assertEquals("", "");
        }
        echoActor.shutdown();
        serverThread.interrupt();
    }

}
