package diffiehelman;

import diffiehellman.Math;
import org.junit.Test;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import static java.math.BigInteger.valueOf;
import static org.junit.Assert.*;

public class MathTest {

    // ==================== ModPow ====================

    @Test
    public void testModPow() {
        assertEquals(valueOf(81), valueOf(3).modPow(valueOf(4), valueOf(1000)));
    }

    @Test
    public void testModPowReducesResult() {
        assertEquals(valueOf(1), valueOf(3).modPow(valueOf(4), valueOf(80)));
    }

    @Test
    public void testModPowZeroPower() {
        assertEquals(valueOf(1), valueOf(5).modPow(valueOf(0), valueOf(100)));
    }

    @Test
    public void testModPowFirstPower() {
        assertEquals(valueOf(5), valueOf(5).modPow(valueOf(1), valueOf(100)));
    }

    @Test
    public void testModPowZeroBase() {
        assertEquals(valueOf(0), valueOf(0).modPow(valueOf(5), valueOf(100)));
    }

    @Test
    public void testModPowOneBase() {
        assertEquals(valueOf(1), valueOf(1).modPow(valueOf(100), valueOf(17)));
    }

    @Test
    public void testModPowOne() {
        assertEquals(valueOf(0), valueOf(5).modPow(valueOf(3), valueOf(1)));
    }

    @Test
    public void testModPowZeroPowerModuleOne() {
        assertEquals(valueOf(0), valueOf(5).modPow(valueOf(0), valueOf(1)));
    }

    @Test
    public void testModPowBaseEqualsModule() {
        assertEquals(valueOf(0), valueOf(7).modPow(valueOf(5), valueOf(7)));
    }

    @Test
    public void testModPowBaseGreaterThanModule() {
        assertEquals(valueOf(4), valueOf(12).modPow(valueOf(2), valueOf(5)));
    }

    @Test
    public void testModPowOddPower() {
        assertEquals(valueOf(5), valueOf(3).modPow(valueOf(5), valueOf(7)));
    }

    @Test
    public void testModPowLargePower() {
        assertEquals(valueOf(1), valueOf(2).modPow(valueOf(100), valueOf(101)));
    }

    @Test
    public void testModPowOverflow() {
        assertEquals(valueOf(1), valueOf(50000).modPow(valueOf(2), valueOf(50001)));
    }

    @Test
    public void testModPowBeyondLongRange() {
        var modulus = BigInteger.TWO.pow(128);
        var base = modulus.subtract(BigInteger.ONE);
        var oddExponent = BigInteger.TWO.pow(80).add(BigInteger.ONE);

        assertEquals(base, base.modPow(oddExponent, modulus));
    }


    // ==================== Euler Function ====================

    @Test
    public void testCalcEulerFunction() {
        assertEquals(valueOf(16), Math.calcEulerFunction(valueOf(17)));
    }

    @Test
    public void testCalcEulerFunctionOne() {
        assertEquals(valueOf(1), Math.calcEulerFunction(valueOf(1)));
    }

    @Test
    public void testCalcEulerFunctionTwo() {
        assertEquals(valueOf(1), Math.calcEulerFunction(valueOf(2)));
    }

    @Test
    public void testCalcEulerFunctionPrimeNumbers() {
        assertEquals(valueOf(2), Math.calcEulerFunction(valueOf(3)));
        assertEquals(valueOf(6), Math.calcEulerFunction(valueOf(7)));
        assertEquals(valueOf(12), Math.calcEulerFunction(valueOf(13)));
        assertEquals(valueOf(96), Math.calcEulerFunction(valueOf(97)));
    }

    @Test
    public void testCalcEulerFunctionCompositeNumbers() {
        assertEquals(valueOf(4), Math.calcEulerFunction(valueOf(12)));
        assertEquals(valueOf(8), Math.calcEulerFunction(valueOf(15)));
        assertEquals(valueOf(12), Math.calcEulerFunction(valueOf(36)));
        assertEquals(valueOf(40), Math.calcEulerFunction(valueOf(100)));
    }

    @Test
    public void testCalcEulerFunctionPowerOfTwo() {
        assertEquals(valueOf(2), Math.calcEulerFunction(valueOf(4)));
        assertEquals(valueOf(4), Math.calcEulerFunction(valueOf(8)));
        assertEquals(valueOf(8), Math.calcEulerFunction(valueOf(16)));
        assertEquals(valueOf(512), Math.calcEulerFunction(valueOf(1024)));
    }

    @Test
    public void testCalcEulerFunctionPrimePower() {
        assertEquals(valueOf(6), Math.calcEulerFunction(valueOf(9)));
        assertEquals(valueOf(18), Math.calcEulerFunction(valueOf(27)));
        assertEquals(valueOf(100), Math.calcEulerFunction(valueOf(125)));
    }

    @Test
    public void testCalcEulerFunctionMultipleFactors() {
        assertEquals(valueOf(48), Math.calcEulerFunction(valueOf(210)));
    }

    @Test
    public void testCalcEulerFunctionBeyondLongRange() {
        var powerOfTwo = BigInteger.TWO.pow(100);

        assertEquals(powerOfTwo, Math.calcEulerFunction(powerOfTwo.multiply(valueOf(3))));
    }


    // ==================== GCD ====================

    @Test
    public void testGcd() {
        assertEquals(valueOf(4), Math.gcd(valueOf(64), valueOf(52)));
    }

    @Test
    public void testGcdEqualNumbers() {
        assertEquals(valueOf(12), Math.gcd(valueOf(12), valueOf(12)));
    }

    @Test
    public void testGcdOne() {
        assertEquals(valueOf(1), Math.gcd(valueOf(1), valueOf(12)));
        assertEquals(valueOf(1), Math.gcd(valueOf(12), valueOf(1)));
    }

    @Test
    public void testGcdCoprimeNumbers() {
        assertEquals(valueOf(1), Math.gcd(valueOf(17), valueOf(19)));
        assertEquals(valueOf(1), Math.gcd(valueOf(8), valueOf(15)));
    }

    @Test
    public void testGcdDivisibleNumbers() {
        assertEquals(valueOf(5), Math.gcd(valueOf(25), valueOf(5)));
        assertEquals(valueOf(12), Math.gcd(valueOf(12), valueOf(144)));
    }

    @Test
    public void testGcdFirstZero() {
        assertEquals(valueOf(15), Math.gcd(valueOf(0), valueOf(15)));
    }

    @Test
    public void testGcdSecondZero() {
        assertEquals(valueOf(15), Math.gcd(valueOf(15), valueOf(0)));
    }

    @Test
    public void testGcdBothZero() {
        assertEquals(valueOf(0), Math.gcd(valueOf(0), valueOf(0)));
    }

    @Test
    public void testGcdReversedArguments() {
        assertEquals(valueOf(4), Math.gcd(valueOf(52), valueOf(64)));
        assertEquals(Math.gcd(valueOf(48), valueOf(36)), Math.gcd(valueOf(36), valueOf(48)));
    }

    @Test
    public void testGcdLargeNumbers() {
        assertEquals(valueOf(100000), Math.gcd(valueOf(1000000), valueOf(900000)));
    }

    @Test
    public void testGcdBeyondLongRange() {
        var commonFactor = BigInteger.TWO.pow(100);

        assertEquals(commonFactor, Math.gcd(commonFactor.multiply(valueOf(15)), commonFactor.multiply(valueOf(22))));
    }

    @Test
    public void testGcdNegativeNumbers() {
        assertEquals(valueOf(4), Math.gcd(valueOf(-64), valueOf(-52)));
        assertEquals(valueOf(4), Math.gcd(valueOf(64), valueOf(-52)));
        assertEquals(valueOf(15), Math.gcd(valueOf(-15), BigInteger.ZERO));
    }

    @Test
    public void testGcdFibonacciNumbers() {
        assertEquals(valueOf(1), Math.gcd(valueOf(144), valueOf(233)));
    }


    // ==================== Factorize ====================

    @Test
    public void testFactorize() {
        var expected = new ArrayList<Math.Factor>();
        expected.add(new Math.Factor(valueOf(2), valueOf(2)));
        expected.add(new Math.Factor(valueOf(3), valueOf(1)));

        assertEquals(expected, Math.factorize(valueOf(12)));
    }

    @Test
    public void testFactorizeOne() {
        assertTrue(Math.factorize(valueOf(1)).isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFactorizeZero() {
        Math.factorize(BigInteger.ZERO);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFactorizeNegativeNumber() {
        Math.factorize(valueOf(-12));
    }

    @Test
    public void testFactorizeTwo() {
        var expected = List.of(new Math.Factor(valueOf(2), valueOf(1)));

        assertEquals(expected, Math.factorize(valueOf(2)));
    }

    @Test
    public void testFactorizePrimeNumber() {
        var expected = List.of(new Math.Factor(valueOf(17), valueOf(1)));

        assertEquals(expected, Math.factorize(valueOf(17)));
    }

    @Test
    public void testFactorizeLargePrimeRemainder() {
        var prime = valueOf(2_147_483_647);
        var expected = List.of(
                new Math.Factor(BigInteger.TWO, valueOf(100)),
                new Math.Factor(prime, BigInteger.ONE)
        );

        assertEquals(expected, Math.factorize(BigInteger.TWO.pow(100).multiply(prime)));
    }

    @Test
    public void testFactorizePowerOfTwo() {
        var expected = List.of(new Math.Factor(valueOf(2), valueOf(10)));

        assertEquals(expected, Math.factorize(valueOf(1024)));
    }

    @Test
    public void testFactorizePrimePower() {
        var expected = List.of(new Math.Factor(valueOf(3), valueOf(4)));

        assertEquals(expected, Math.factorize(valueOf(81)));
    }

    @Test
    public void testFactorizeMultipleFactors() {
        var expected = List.of(
                new Math.Factor(valueOf(2), valueOf(3)),
                new Math.Factor(valueOf(3), valueOf(2)),
                new Math.Factor(valueOf(5), valueOf(1))
        );

        assertEquals(expected, Math.factorize(valueOf(360)));
    }

    @Test
    public void testFactorizeDistinctFactors() {
        var expected = List.of(
                new Math.Factor(valueOf(2), valueOf(1)),
                new Math.Factor(valueOf(3), valueOf(1)),
                new Math.Factor(valueOf(5), valueOf(1)),
                new Math.Factor(valueOf(7), valueOf(1))
        );

        assertEquals(expected, Math.factorize(valueOf(210)));
    }

    @Test
    public void testFactorizeProductOfTwoPrimes() {
        var expected = List.of(
                new Math.Factor(valueOf(17), valueOf(1)),
                new Math.Factor(valueOf(19), valueOf(1))
        );

        assertEquals(expected, Math.factorize(valueOf(323)));
    }

    @Test
    public void testFactorizePrimeSquare() {
        var expected = List.of(new Math.Factor(valueOf(11), valueOf(2)));

        assertEquals(expected, Math.factorize(valueOf(121)));
    }

    @Test
    public void testFactorizeBeyondLongRange() {
        var expected = List.of(
                new Math.Factor(BigInteger.TWO, valueOf(100)),
                new Math.Factor(valueOf(3), BigInteger.ONE)
        );

        assertEquals(expected, Math.factorize(BigInteger.TWO.pow(100).multiply(valueOf(3))));
    }


    // ==================== IsPrime ====================

    @Test
    public void testIsPrime() {
        assertTrue(Math.isPrime(valueOf(5)));
        assertFalse(Math.isPrime(valueOf(12)));
    }

    @Test
    public void testIsPrimeNegativeNumbers() {
        assertFalse(Math.isPrime(valueOf(-1)));
        assertFalse(Math.isPrime(valueOf(-17)));
    }

    @Test
    public void testIsPrimeZero() {
        assertFalse(Math.isPrime(valueOf(0)));
    }

    @Test
    public void testIsPrimeOne() {
        assertFalse(Math.isPrime(valueOf(1)));
    }

    @Test
    public void testIsPrimeTwo() {
        assertTrue(Math.isPrime(valueOf(2)));
    }

    @Test
    public void testIsPrimeThree() {
        assertTrue(Math.isPrime(valueOf(3)));
    }

    @Test
    public void testIsPrimeEvenNumbers() {
        assertFalse(Math.isPrime(valueOf(4)));
        assertFalse(Math.isPrime(valueOf(8)));
        assertFalse(Math.isPrime(valueOf(10)));
        assertFalse(Math.isPrime(valueOf(14)));
        assertFalse(Math.isPrime(valueOf(100)));
    }

    @Test
    public void testIsPrimeOddCompositeNumbers() {
        assertFalse(Math.isPrime(valueOf(9)));
        assertFalse(Math.isPrime(valueOf(15)));
        assertFalse(Math.isPrime(valueOf(21)));
        assertFalse(Math.isPrime(valueOf(35)));
    }

    @Test
    public void testIsPrimePerfectSquares() {
        assertFalse(Math.isPrime(valueOf(25)));
        assertFalse(Math.isPrime(valueOf(49)));
        assertFalse(Math.isPrime(valueOf(121)));
    }

    @Test
    public void testIsPrimeSeveralPrimes() {
        assertTrue(Math.isPrime(valueOf(7)));
        assertTrue(Math.isPrime(valueOf(11)));
        assertTrue(Math.isPrime(valueOf(17)));
        assertTrue(Math.isPrime(valueOf(97)));
        assertTrue(Math.isPrime(valueOf(101)));
    }

    @Test
    public void testIsPrimeLargeNumbers() {
        assertTrue(Math.isPrime(valueOf(104729)));
        assertFalse(Math.isPrime(valueOf(104730)));
    }

    @Test
    public void testIsPrimeCompositeBeyondLongRange() {
        var composite = BigInteger.TWO.pow(100).add(BigInteger.ONE).multiply(valueOf(3));

        assertFalse(Math.isPrime(composite));
    }
}
