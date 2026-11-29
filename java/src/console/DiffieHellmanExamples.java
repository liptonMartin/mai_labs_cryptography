package console;

import diffiehellman.DiffieHellman;
import diffiehellman.OsPipeClient;
import diffiehellman.PrimitiveRootOfUnityGenerator;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class DiffieHellmanExamples {
    public static void Demo() throws IOException {
        var bitLength = 512;
        var random = new Random();

        var mod = BigInteger.probablePrime(bitLength, random);

        var roots = PrimitiveRootOfUnityGenerator.generate(mod);
        var root = roots.getFirst();

        var stringMod = String.valueOf(mod);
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

            var key = DiffieHellman.getKey(client, mod, root, bitLength);

            System.err.println("First process key: " + key);
        }
    }
}
