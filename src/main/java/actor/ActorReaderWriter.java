package actor;
import fpinjava.Result;
import inout.InputOutput;
import tuple.Tuple;

class ActorReaderWriter extends AbstractActor<String> implements InputOutput {

    private final ActorReader reader;
    private final Actor<String> actor;


    private ActorReaderWriter(String id, Actor<String> actor, long zeit) {
        super(id, Type.SERIAL);
        this.actor = actor;
        this.reader = ActorReader.actorReader(id + "_Leser", zeit);
    }

    //Fabrikmethode aus der Aufgabenstellung
    static ActorReaderWriter actorReaderWriter(String id, Actor<String> actor, long zeit) {
        return new ActorReaderWriter(id, actor, zeit);

    }
    @Override
    public void onReceive(String message, Result<Actor<String>> sender){
        reader.onReceive(message, sender);
    }
    @Override
    public Result<Tuple<String, inout.Input>> readLine(){
        return reader.readLine();
    }
    @Override
    public void shutdownInput(){
        reader.shutdownInput();
    }
    @Override
    public void print(String s){
        actor.tell(s, self());
    }
    @Override
    public void printline(String s){
        print(s + "\n");
    }
    @Override
    public void printLine(String s){
        printLine(s);
    }
    @Override
    public void shutdownOutput(){
        shutdownOutput();
    }
     // print bracuht man niicht, da man es schon beim output hat und muss halt benutzen


}