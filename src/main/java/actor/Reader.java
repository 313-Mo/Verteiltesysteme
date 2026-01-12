package actor;

import fpinjava.Result;
import inout.Input;

public class Reader extends AbstractActor<String> {

    private  final String ende = "\u0004";
    private final Input input;
    private final Result<Actor<String>> producer ;
    private final boolean end;

    public Reader(String id, Input input, Result<Actor<String>> producer, boolean end) {
        super(id, Type.SERIAL);
        this.input = input;
        this.producer = producer;
        this.end = end;
    }


    @Override
    public void onReceive(String message, Result<Actor<String>> sender){
        sender.forEach(a -> {
            Result<Actor<String>> absender = producer.isEmpty() ? self() : producer;
            input.readLines().forEach(line -> a.tell(line, absender));
            if (end){
                a.tell(ende, absender);
            }

            input.shutdownInput();
        });
    }
}


