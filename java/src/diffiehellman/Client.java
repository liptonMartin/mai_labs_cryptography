package diffiehellman;

import java.io.IOException;

public interface Client {
    void send(byte[] message) throws IOException;

    byte[] receive() throws IOException;
}
