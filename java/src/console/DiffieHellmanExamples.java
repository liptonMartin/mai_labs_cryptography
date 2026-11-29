package console;

import diffiehellman.Math;
import diffiehellman.OsPipeClient;
import diffiehellman.PrimitiveRootOfUnityGenerator;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class DiffieHellmanExamples {
    public static void Demo() throws IOException {
        var p = 1_000_003;
        var roots = PrimitiveRootOfUnityGenerator.generate(p);
        var root = roots[0];

        var stringMod = String.valueOf(p);
        var stringRoot = String.valueOf(root);

        try (
                var process = new ProcessBuilder(
                        "java",
                        "-cp",
                        System.getProperty("java.class.path"),
                        "console.DiffieHellmanSecondProcess",
                        stringMod,
                        stringRoot
                ).redirectError(ProcessBuilder.Redirect.INHERIT).start();

                var writer = process.outputWriter(StandardCharsets.UTF_8);
                var reader = process.inputReader(StandardCharsets.UTF_8);
        ) {
            System.err.println("First process started");

            var client = new OsPipeClient(reader, writer);

            var random = new Random();
            int number = random.nextInt(1_000_000, 2_000_000);

            var powNumber = Math.binaryPowModule(root, number, p);
            var message = String.valueOf(powNumber);

            client.send(message);
            message = client.receive();

            var key = Integer.parseInt(message);
            key = Math.binaryPowModule(key, number, p);

            System.err.println("First process key: " + key);
        }
    }
}
