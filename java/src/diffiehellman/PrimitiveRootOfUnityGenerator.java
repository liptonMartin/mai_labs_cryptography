package diffiehellman;


import java.util.ArrayList;

public class PrimitiveRootOfUnityGenerator {
    public static int[] generate(int mod) {
        checkMod(mod);

        var eulerFunction = Math.calcEulerFunction(mod);
        var factorizedEulerFunction = Math.factorize(eulerFunction);

        var firstPrimitiveRootOfUnity = calcFirstPrimitiveRootOfUnity(mod, eulerFunction, factorizedEulerFunction);
        if (firstPrimitiveRootOfUnity == -1)
            throw new RuntimeException("Internal error: the first primitive root of unity not found!");

        return generateAllPrimitiveRootsOfUnity(firstPrimitiveRootOfUnity, eulerFunction, mod);
    }

    private static int calcFirstPrimitiveRootOfUnity(int mod, int eulerFunction, ArrayList<Math.Factor> factorizedEulerFunction) {
        for (int g = 1; g < mod; ++g) {
            if (Math.gcd(g, mod) != 1)
                continue;

            var flag = true;
            for (var factor : factorizedEulerFunction) {
                var base = factor.base();
                if (Math.binaryPowModule(g, eulerFunction / base, mod) == 1) {
                    flag = false;
                    break;
                }
            }

            if (flag)
                return g;
        }

        return -1;
    }

    private static int[] generateAllPrimitiveRootsOfUnity(int root, int eulerFunction, int mod) {
        var resultLength = Math.calcEulerFunction(eulerFunction);
        var result = new int[resultLength];
        var index = 0;

        result[index++] = root;

        for (int k = 2; k < eulerFunction; ++k) {
            if (Math.gcd(k, eulerFunction) != 1)
                continue;

            result[index++] = Math.binaryPowModule(root, k, mod);
        }

        return result;
    }

    private static void checkMod(int mod) {
        if (mod == 2 || mod == 4)
            return;

        var factorized = Math.factorize(mod);
        if (factorized.size() == 1) {
            var a = factorized.getFirst().base();
            if (a != 2 && Math.isPrime(a))
                return;

            throw new IllegalArgumentException(String.format("mod %s not supported, support 2, 4, p^k, 2*p^k", mod));
        }

        if (factorized.size() == 2) {
            var a = factorized.getFirst();
            var b = factorized.get(1);

            if (checkMod(a, b) || checkMod(b, a))
                return;

            throw new IllegalArgumentException(String.format("mod %s not supported, support 2, 4, p^k, 2*p^k", mod));
        }

        throw new IllegalArgumentException(String.format("mod %s not supported, support 2, 4, p^k, 2*p^k", mod));
    }

    private static boolean checkMod(Math.Factor a, Math.Factor b) {
        return a.base() == 2 && a.power() == 1 && Math.isPrime(b.base());
    }
}
