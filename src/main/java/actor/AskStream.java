package actor;

import stream.Stream;
import tuple.Tuple;

import java.util.stream.Stream.Builder;

public class AskStream {
   public static Stream<String> ask(Actor<String> actor, String message, long zeit) {

       ActorReaderWriter arw = ActorReaderWriter.actorReaderWriter("AskStream", actor, zeit);
       actor.tell(message, arw);


       return Stream.unfold(arw.readLine(),
               r -> r.map(t -> new Tuple<>(t.fst, ((ActorReaderWriter) t.snd).readLine())));
   }



}
