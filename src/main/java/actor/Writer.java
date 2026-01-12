package actor;

import fpinjava.Result;
import inout.Input;
import inout.Output;

public class Writer extends AbstractActor<String>{

    private final String end = "\u0004";
    private final Output output;
    private final Input input;
    private final boolean Transceiver;

    public Writer(String id, Input input, Output output) {
        this(id, input, output, false);

    }
    public Writer(String id, Input input,  Output output, boolean Transceiver) {
        super(id, Type.SERIAL);
        this.output = output;
        this.input = input;
        this.Transceiver = Transceiver;
    }

    @Override
    public void onReceive(String message, Result<Actor<String>> sender){
        Result.of(message)
                .forEach(msg -> {
                    if(msg.equals(end)){
                        if(Transceiver){
                            output.printline(end);
                        }
                        output.shutdownOutput(); // EOT zeichen
                    } else {
                        output.printline(msg);
                    }
        });
    }

    public void start(Result<Actor<String>> consumer){
        Reader reader = new Reader("Leser", input, self(), !Transceiver);
        reader.tell("", consumer);
    }
    public Result<Actor<String>> self(){
        return Result.of(this);
    }



}
