package echo.actor;

import static org.junit.jupiter.api.Assertions.assertEquals;

import actor.Writer;
import inout.ScriptReader;
import inout.ScriptWriter;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public  class Input2OutputTest {

	@ParameterizedTest
	@CsvSource({"'Hallo'",
							"'HalloHallo'"})
	public void test(String s) throws InterruptedException {
        ScriptReader input = new ScriptReader(s);
        ScriptWriter output = new ScriptWriter();
        Writer writer = new Writer("test", input, output);
        writer.start(writer.self());
        Thread.sleep(1000);

    String actual = output.toString().trim();
    assertEquals(s, actual);

  }
}
