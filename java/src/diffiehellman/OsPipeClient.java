package diffiehellman;

import java.io.*;

public class OsPipeClient implements Client {
    private final BufferedReader input;
    private final BufferedWriter output;

    public OsPipeClient(BufferedReader input, BufferedWriter output) {
        this.input = input;
        this.output = output;
    }

    @Override
    public void send(String message) throws IOException {
        output.write(message);
        output.newLine();
        output.flush();
    }

    @Override
    public String receive() throws IOException {
        return input.readLine();
    }
}
