package diffiehellman;

import java.io.IOException;

public interface Client {
    void send(String message) throws IOException;

    String receive() throws IOException;
}
