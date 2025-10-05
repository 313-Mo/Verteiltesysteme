package inout;

public interface Output {

        void print(String s);

        default void printLine(String s){
            print(s+"\n");
        }

    void printline(String s);

    void shutdownOutput();
}


