package inout;

import java.io.PrintWriter;

public class ConsoleWriter extends AbstractWriter {
    private ConsoleWriter() {
        super (new PrintWriter (System.out, true));
    }
    public static ConsoleWriter stdout(){
        return new ConsoleWriter();
    }
}
