package echo.runnable;

import inout.ScriptReader;
import inout.ScriptWriter;
import list.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public  class Input2OutputTest {

	@ParameterizedTest
	@CsvSource({"'Hallo1\nHallo2'",
							"'HalloHallo\njaja'"})
	public void test(String s) {
		String[] lines = s.split("\n");
		ScriptReader in = new ScriptReader(lines);
		ScriptWriter out = new ScriptWriter();
		Input2Output.input2output(in, out).run();
		String expected = s + "\n";
		 String  actual = out.toString();

		assertEquals(expected, actual);
	}
}
