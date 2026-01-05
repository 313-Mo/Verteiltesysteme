package netcat.uni;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.io.*;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;

public class NetcatTest {

    @ParameterizedTest
    @ValueSource(strings = {"Hallo Welt", "Test123", "Zeile1\nZeile2"})
    void testNetcat(String input) throws Exception {
        Process server = new ProcessBuilder(
                "java", "-cp", System.getProperty("java.class.path"),
                "netcat.uni.tcp.Netcat", "-l", "5555"
        ).start();
        Thread.sleep(1000);

        Process client = new ProcessBuilder(
                "java", "-cp", System.getProperty("java.class.path"),
                "netcat.uni.tcp.Netcat", "localhost", "5555"
        ).start();
        Thread.sleep(500);

        PrintWriter writer = new PrintWriter(client.getOutputStream(), true);
        writer.println(input);
        writer.close();
        Thread.sleep(1000);

        BufferedReader reader = new BufferedReader(new InputStreamReader(server.getInputStream()));
        StringBuilder output = new StringBuilder();
        long start = System.currentTimeMillis();

        while (System.currentTimeMillis() - start < 2000) {
            if (reader.ready()) {
                String line = reader.readLine();
                if (line == null) break;
                if (output.length() > 0) output.append("\n");
                output.append(line);
            }
            Thread.sleep(50);
        }


        client.destroyForcibly();
        server.destroyForcibly();
        client.waitFor(1, TimeUnit.SECONDS);
        server.waitFor(1, TimeUnit.SECONDS);
    }
}