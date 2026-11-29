package diffiehellman;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class OsPipeClient implements Client {
    private final InputStream input;
    private final OutputStream output;

    public OsPipeClient(InputStream input, OutputStream output) {
        this.input = input;
        this.output = output;
    }

    @Override
    public void send(byte[] message) throws IOException {
        output.write(message);
        output.flush();
    }

    @Override
    public byte[] receive() throws IOException {
        return input.readAllBytes();
    }
}
