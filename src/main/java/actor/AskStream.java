package actor;

import stream.Stream;
import tuple.Tuple;

public class AskStream {
   public static Stream<String> ask(Actor<String> actor, String message, long zeit) {

       ActorReaderWriter arw = ActorReaderWriter.actorReaderWriter("AskStream", actor, zeit);
       actor.tell(message, arw);
       return Stream.unfold(arw.readLine(),
               r -> r.map(t -> new Tuple<>(t.fst, ((ActorReaderWriter) t.snd).readLine())));
   } // INput interface angucken da hat man es schon implementiert und man soll es nur am besten verwenden
    // übersehen ==> guck nach

public static Stream<String> ask(Writer transceiver, String message, long timeout){
       ActorReaderWriter actorrw= ActorReaderWriter.actorReaderWriter("AskStream", transceiver, timeout);
       transceiver.start(actorrw.self());
       transceiver.tell(message, actorrw.self());
       return Stream.unfold(actorrw.readLine(),
               r -> r.map ( t ->
                       new Tuple<>(t.fst, ((ActorReaderWriter) t.snd).readLine())));
}





}
