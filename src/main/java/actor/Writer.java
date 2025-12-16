package actor;

import fpinjava.Result;
import inout.Input;
import inout.Output;

public class Writer extends AbstractActor<String>{

    private final String end = "\u0004";
    private final Output output;
    private final Reader reader;
    public Writer(String id, Input input,  Output output) {
        super(id, Type.SERIAL);
        this.output = output;
        this.reader = new Reader(id + "leser", input, Result.empty());
    }

    @Override
    public void onReceive(String message, Result<Actor<String>> sender){
        Result.of(message)
                .forEach(msg -> {
                    if(msg.equals(end)){
                        output.shutdownOutput(); // EOT zeichen
                    } else {
                        output.printline(msg);
                    }
        });
    }

    public void start(){
        reader.tell("", self());
    }

    public void start(Result<Actor<String>> consumer){
        reader.tell("", consumer);
    }



}
