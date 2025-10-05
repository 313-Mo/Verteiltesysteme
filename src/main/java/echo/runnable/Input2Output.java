package echo.runnable;
import inout.Input;
import inout.Output;

public class Input2Output{
    public static Runnable input2output(Input in, Output out){
        return () -> {
            in.readLines().forEach(out::printLine);
        };
    }

}
