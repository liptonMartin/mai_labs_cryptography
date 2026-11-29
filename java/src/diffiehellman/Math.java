package diffiehellman;

import java.util.ArrayList;

public class Math {
    public record Factor(int base, int power) {
    }

    public static int binaryPowModule(int a, int n, int mod) {
        long result = 1;
        long acc = a;

        while (n != 0) {
            if ((n & 1) == 1)
                result = (result * acc) % mod;

            acc = (acc * acc) % mod;
            n >>= 1;
        }

        return (int)(result % mod);
    }

    public static int calcEulerFunction(int n) {
        var factorized = factorize(n);

        var result = n;
        for (var factor : factorized) {
            result /= factor.base;
            result *= (factor.base - 1);
        }

        return result;
    }

    public static int gcd(int a, int b) {
        while (a != 0 && b != 0) {
            if (b > a) {
                var tmp = a;
                a = b;
                b = tmp;
            }

            a = a % b;
        }

        return a + b;
    }

    public static ArrayList<Factor> factorize(int number) {
        var result = new ArrayList<Factor>();
        var divisor = 2;
        while (divisor <= number) {
            var power = 0;
            while (number % divisor == 0) {
                ++power;
                number /= divisor;
            }

            if (power != 0)
                result.add(new Factor(divisor, power));

            ++divisor;
        }

        if (number != 1)
            result.add(new Factor(number, 1));

        return result;
    }

    public static boolean isPrime(int number) {
        if (number == 2)
            return true;

        if (number <= 1 || number % 2 == 0)
            return false;

        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0)
                return false;
        }

        return true;
    }
}
