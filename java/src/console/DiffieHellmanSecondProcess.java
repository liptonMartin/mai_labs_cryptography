package console;

import diffiehellman.DiffieHellman;
import diffiehellman.Math;
import diffiehellman.OsPipeClient;

import java.io.*;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class DiffieHellmanSecondProcess {
    static void main(String[] args) throws IOException {
        // процесс должен быть запущен с двумя параметрами , модуль p и примитивный корень g
        var pid = ProcessHandle.current().pid();
        System.err.println("Second process started, pid: " + pid);

        var bitLength = 1024;

        var p = new BigInteger(args[0]);
        var g = new BigInteger(args[1]);

        var reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        var writer = new BufferedWriter(new OutputStreamWriter(System.out, StandardCharsets.UTF_8));

        var client = new OsPipeClient(reader, writer);

        var key = DiffieHellman.getKey(client, p, g, bitLength);

        System.err.println("Second process key: " + key);
    }
}
