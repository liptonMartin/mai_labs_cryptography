package diffiehellman;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Random;
import java.util.function.UnaryOperator;

public class DiffieHellman {
    public static BigInteger getKey(Client client, BigInteger mod, BigInteger root, int numBits, UnaryOperator<BigInteger> f) throws IOException {
        var random = new Random();
        var number = new BigInteger(numBits, random);

        var powNumber = root.modPow(number, mod);
        var message = String.valueOf(powNumber);

        client.send(message);
        message = client.receive();

        var response = new BigInteger(message);
        response = response.modPow(number, mod);

        return f.apply(response);
    }

}
