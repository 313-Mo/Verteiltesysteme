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
        // wenn wir absichern können wie viele elemente wir benötigen
        // Kapazität ist wichtig, da es bestimmt wird wie viele elemente wir speichern können ( Laufzeit)
        // LinkedBlockingDeque, hier kann man es auch verwenden.
        // Die beide eignen sich beseer für unseren Fall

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
