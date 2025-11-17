package actor;

import fpinjava.Result;
import inout.Input;

public class Reader extends AbstractActor<String> {

    private  final String ende = "";
    private final Input input;

    public Reader(String id, Input input) {
        super(id, Type.SERIAL);
        this.input = input;
    }


    @Override
    public void onReceive(String message, Result<Actor<String>> sender){
        sender.forEach(absender -> {
            input.readLines().forEach(line -> absender.tell(line, self()));
            absender.tell(ende, self());
            input.shutdownInput();
        });
    }
}


