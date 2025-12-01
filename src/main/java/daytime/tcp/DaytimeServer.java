package daytime.tcp;
import inout.Output;
import inout.TCPWriter;
import java.time.LocalDateTime;

public class DaytimeServer {

    public static void main(String[] args) throws Exception {
        int port;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        } else {
            port = 5013;
        }
        System.out.println("Server läuft auf Port " + port + "...");
        while (true) {
        Output output = TCPWriter.accept(port).call();
            System.out.println("Client verbunden: ");
            output.printline(LocalDateTime.now().toString());
            output.shutdownOutput();
            System.out.println("Verbindung geschlossen\n");
        }
    }
}
