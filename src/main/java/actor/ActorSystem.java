package actor;

import fpinjava.Result;
import inout.Input;
import inout.InputOutput;
import inout.TCPReaderWriter;

import java.util.concurrent.Callable;

public class ActorSystem {
    public static Runnable publish2one(Actor<String> actor, int port) {
        return () -> {
            boolean success = false;
            InputOutput tcpIO = null;
            TCPTransceiver transceiver = null;
            TransceiverReader transceiverReader = null;

            try {
                tcpIO = TCPReaderWriter.accept(port).call();
                if (tcpIO != null) {
                    transceiver = TCPTransceiver.tcpTransceiver("serverTransceiver_" + port, tcpIO, 1000);
                    if (transceiver != null) {
                        transceiverReader = new TransceiverReader("serverReader_" + port, transceiver, transceiver.self());
                        if (transceiverReader != null) {
                            transceiverReader.tell("", actor.self());
                            success = true;
                        }
                    }
                }
                if (!success) {
                    throw new RuntimeException("Publish fehlgeschlagen - eine Komponente ist null");
                }
            } catch (Exception e) {
                throw new RuntimeException("Fehler beim Publizieren auf Port " + port, e);
            }
        };
    }


    public static Callable<Writer> actorSelection(String host, int port) {
        return () -> {
            InputOutput tcpIO = TCPReaderWriter.connectTo(host, port).call();
            TCPTransceiver transceiver =
                    TCPTransceiver.tcpTransceiver("clientTransceiver_" + host + ":" + port, tcpIO, 1000);
            return new TransceiverWriter("clientWriter_" + host + ":" + port, transceiver);
        };
    }

    private static class TransceiverReader extends AbstractActor<String> {

        private final Input input;
        private final Result<Actor<String>> producer;

        public TransceiverReader(String id, Input input, Result<Actor<String>> producer) {
            super(id, Type.SERIAL);
            this.input = input;
            this.producer = producer;
        }

        @Override
        public void onReceive(String message, Result<Actor<String>> sender) {
            sender.forEach(consumer -> {
                Result<Actor<String>> absender = producer.isEmpty() ? self() : producer;
                input.readLines().forEach(line -> consumer.tell(line, absender));
                input.shutdownInput();
            });
        }
    }

    private static class TransceiverWriter extends Writer {

        public TransceiverWriter(String id, TCPTransceiver transceiver) {
            super(id, transceiver, transceiver);
        }

    }
}