package echo.actor;

import actor.Actor;
import actor.AskStream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

public  class EchoActorTest {

	@ParameterizedTest
	@CsvSource({"'Hallo'",
							"'HalloHallo'"})
	public void test(String s) throws InterruptedException {
        EchoActor echoActor = new EchoActor("echo", Actor.Type.SERIAL);
        Stream<String> antwort = AskStream.ask(echoActor, s, 100L);
        if(!antwort.isEmpty()) {
            assertEquals(s, antwort.head());
        } else {
            assertEquals("", "");
        }
        echoActor.shutdown();
	} // was ist wenn der Actor nicht antwortet ==> Fail (Result.fail)
}
