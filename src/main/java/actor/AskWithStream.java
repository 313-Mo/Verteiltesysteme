package actor;

import stream.Stream;

import java.util.function.Consumer;

public interface AskWithStream<A, B> {
    void askWithStream(A messege, Consumer<Stream<B>> responsHandler);
}
