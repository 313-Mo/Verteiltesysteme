package actor;

import fpinjava.Result;
import inout.Input;
import inout.InputOutput;
import tuple.Tuple;

public class TCPTransceiver extends AbstractActor<String> implements InputOutput {

    private final ActorReader reader;
    private final InputOutput tcpIO;
    private final String EOT = "\u0004";

    private TCPTransceiver(String id, InputOutput tcpIO, long zeit) {
        super(id, Type.SERIAL);
        this.reader = ActorReader.actorReader(id + "_reader", zeit);
        this.tcpIO = tcpIO;
    }

    public static TCPTransceiver tcpTransceiver(String id, InputOutput tcpIO, long zeit) {
        return new TCPTransceiver(id, tcpIO, zeit);
    }

    @Override
    public void onReceive(String message, Result<Actor<String>> sender) {
        if (message.equals(EOT)) {
            tcpIO.printline(EOT);
            tcpIO.shutdownOutput();
        } else {
            tcpIO.printline(message);
        }
    }

    @Override
    public Result<Tuple<String, Input>> readLine() {
        return reader.readLine();
    }

    @Override
    public void shutdownInput() {
        reader.shutdownInput();
    }
    @Override
    public void print(String s) {
        if (s.equals(EOT)) {
            tcpIO.print(EOT);
            tcpIO.shutdownOutput();
        } else {
            tcpIO.print(s);
        }
    }
    @Override
    public void printline(String s) {
        if (s.equals(EOT)) {
            tcpIO.printline(EOT);
            tcpIO.shutdownOutput();
        } else {
            tcpIO.printline(s);
        }
    }
    @Override
    public void printLine(String s) {
        printline(s);
    }

    @Override
    public void shutdownOutput() {
        tcpIO.shutdownOutput();
    }
}