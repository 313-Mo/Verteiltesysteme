package echo.actor;

import actor.Actor;
import actor.AskWithStream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import stream.Stream;

import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.assertEquals;

public  class EchoActorTest {

	@ParameterizedTest
	@CsvSource({"'Hallo'",
							"'HalloHallo'"})
	public void test(String s) throws InterruptedException {
        EchoActor echoActor = new EchoActor("echo", Actor.Type.SERIAL);
        AskStreamActor askActor = new AskStreamActor("ask", Actor.Type.SERIAL);

        Stream<String> antwort = askActor.ask(s);

        assertEquals(s, antwort.headOption().getOrElse(""));

        echoActor.shutdown();
        askActor.shutdown();
	}
}
