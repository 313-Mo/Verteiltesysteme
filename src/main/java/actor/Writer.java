package actor;

import fpinjava.Result;
import inout.Input;
import inout.Output;
import inout.ScriptReader;


public class Writer extends AbstractActor<String>{

    private final String end = "";
    private final Output output;
    private final Reader reader;
    public Writer(String id, Input input,  Output output) {
        super(id, Type.SERIAL);
        this.output = output;
        this.reader = new Reader(id + "leser", input);
    }

    @Override
    public void onReceive(String message, Result<Actor<String>> sender){
        Result.of(message)
                .forEach(msg -> {
                    if(sender.equals(msg)){
                        output.shutdownOutput();
                    } else {
                        output.print(msg);
                    }
        });
    }

    public void start(){
        reader.tell("", self());
    }



}
