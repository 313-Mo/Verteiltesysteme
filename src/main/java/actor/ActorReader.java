package actor;

import fpinjava.Result;
import inout.Input;
import tuple.Tuple;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

class ActorReader extends AbstractActor<String> implements Input {

    private final long zeit;
    private final BlockingQueue<String> queue;
    private final int size = 20;
    private final boolean aktiv = true;

    private ActorReader(String id, long zeit, int size){
        super(id, Type.SERIAL);
        this.zeit = zeit;
        this.queue = new ArrayBlockingQueue<>(size);
    }
     //Fabrikmethode aus der Aufgabenstellung
     public static  ActorReader actorReader(String id, long zeit) {
        return new ActorReader(id, zeit, 20);
     }
     @Override
    public void onReceive(String message, Result<Actor<String>> sender){
       boolean result = aktiv && queue.offer(message);
    }
    @Override
    public Result<Tuple<String, Input>> readLine(){
        return Result.of(() -> queue.poll(zeit, TimeUnit.MICROSECONDS))
                .flatMap(massage -> Result.of(()-> massage))
                .filter(massage -> massage != null, "Keine NAchrichten vorhanden")
                .map(massage -> new Tuple<>(massage, this));
    }


    @Override
    public void shutdownInput() {
        shutdown();
    }


}
