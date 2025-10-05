package inout;

import fpinjava.Result;
import stream.Stream;
import tuple.Tuple;

public interface Input {

    Result<Tuple<String, Input>> readLine();

    default Result<Tuple<Integer, Input>> readInt(){
        // Ihre Aufgabe
        return readLine().flatMap(t ->
                readIntMaybe(t.fst).map(n ->
                        new Tuple<>(n, t.snd)
                )
        );
    }

    static Result<Integer> readIntMaybe(String s){
        return Result.of(()->Integer.parseInt(s));
    }
    // Die methode bekommt ein s als eingabe und versucht den String in int umzuwandeln
// der Code wird innerhalb von supplier ausgeführt und wenn es klappt, bekommt man ne wert raus , sosnt ne exception
   default Stream<String> readLines() {return Stream.<String,Input>unfold(this, Input::readLine);
    }

     default Stream<Integer> readInts() {
       return Stream.<Integer,Input>unfold(this, Input::readInt);
     }

    void shutdownInput();

}
