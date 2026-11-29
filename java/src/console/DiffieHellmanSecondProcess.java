package console;

import diffiehellman.Math;
import diffiehellman.OsPipeClient;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class DiffieHellmanSecondProcess {
    static void main(String[] args) throws IOException {
        // процесс должен быть запущен с двумя параметрами , модуль p и примитивный корень g
        var pid = ProcessHandle.current().pid();
        System.err.println("Second process started, pid: " + pid);

        var p = Integer.parseInt(args[0]);
        var g = Integer.parseInt(args[1]);

        var reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        var writer = new BufferedWriter(new OutputStreamWriter(System.out, StandardCharsets.UTF_8));

        var client = new OsPipeClient(reader, writer);

        var random = new Random();
        int number = random.nextInt(1_000_000, 2_000_000);

        var powNumber = Math.binaryPowModule(g, number, p);
        var message = String.valueOf(powNumber);

        client.send(message);
        message = client.receive();

        var key = Integer.parseInt(message);
        key = Math.binaryPowModule(key, number, p);

        System.err.println("Second process key: " + key);
    }
}
