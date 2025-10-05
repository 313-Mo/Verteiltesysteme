package inout;

import java.io.PrintWriter;

public class AbstractWriter {
    protected final PrintWriter writer;

    protected AbstractWriter(PrintWriter writer) {
        this.writer = writer;
    }

    public void print(String s) {
        writer.print(s);
        writer.flush();

    }
    public void println(String s) {
        writer.println(s);
        writer.flush();
    }

    public void shutdownOutput() {
        writer.close();
    }
}
