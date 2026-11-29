package diffiehellman;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Random;

public class DiffieHellman {
    public static BigInteger getKey(Client client, BigInteger mod, BigInteger root, int numBits) throws IOException {
        var random = new Random();
        var number = new BigInteger(numBits, random);

        var powNumber = root.modPow(number, mod);
        var message = String.valueOf(powNumber);

        client.send(message);
        message = client.receive();

        var key = new BigInteger(message);
        return key.modPow(number, mod);
    }

}
