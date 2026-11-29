package diffiehelman;

import diffiehellman.Math;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class MathTest {

    // ==================== BinaryPowModule ====================

    @Test
    public void testBinaryPow() {
        assertEquals(81, Math.binaryPowModule(3, 4, 1000));
    }

    @Test
    public void testBinaryPowModule() {
        assertEquals(1, Math.binaryPowModule(3, 4, 80));
    }

    @Test
    public void testBinaryPowZeroPower() {
        assertEquals(1, Math.binaryPowModule(5, 0, 100));
    }

    @Test
    public void testBinaryPowFirstPower() {
        assertEquals(5, Math.binaryPowModule(5, 1, 100));
    }

    @Test
    public void testBinaryPowZeroBase() {
        assertEquals(0, Math.binaryPowModule(0, 5, 100));
    }

    @Test
    public void testBinaryPowOneBase() {
        assertEquals(1, Math.binaryPowModule(1, 100, 17));
    }

    @Test
    public void testBinaryPowModuleOne() {
        assertEquals(0, Math.binaryPowModule(5, 3, 1));
    }

    @Test
    public void testBinaryPowZeroPowerModuleOne() {
        assertEquals(0, Math.binaryPowModule(5, 0, 1));
    }

    @Test
    public void testBinaryPowBaseEqualsModule() {
        assertEquals(0, Math.binaryPowModule(7, 5, 7));
    }

    @Test
    public void testBinaryPowBaseGreaterThanModule() {
        assertEquals(4, Math.binaryPowModule(12, 2, 5));
    }

    @Test
    public void testBinaryPowOddPower() {
        assertEquals(5, Math.binaryPowModule(3, 5, 7));
    }

    @Test
    public void testBinaryPowLargePower() {
        assertEquals(1, Math.binaryPowModule(2, 100, 101));
    }

    @Test
    public void testBinaryPowOverflow() {
        assertEquals(1, Math.binaryPowModule(50000, 2, 50001));
    }


    // ==================== Euler Function ====================

    @Test
    public void testCalcEulerFunction() {
        assertEquals(16, Math.calcEulerFunction(17));
    }

    @Test
    public void testCalcEulerFunctionOne() {
        assertEquals(1, Math.calcEulerFunction(1));
    }

    @Test
    public void testCalcEulerFunctionTwo() {
        assertEquals(1, Math.calcEulerFunction(2));
    }

    @Test
    public void testCalcEulerFunctionPrimeNumbers() {
        assertEquals(2, Math.calcEulerFunction(3));
        assertEquals(6, Math.calcEulerFunction(7));
        assertEquals(12, Math.calcEulerFunction(13));
        assertEquals(96, Math.calcEulerFunction(97));
    }

    @Test
    public void testCalcEulerFunctionCompositeNumbers() {
        assertEquals(4, Math.calcEulerFunction(12));
        assertEquals(8, Math.calcEulerFunction(15));
        assertEquals(12, Math.calcEulerFunction(36));
        assertEquals(40, Math.calcEulerFunction(100));
    }

    @Test
    public void testCalcEulerFunctionPowerOfTwo() {
        assertEquals(2, Math.calcEulerFunction(4));
        assertEquals(4, Math.calcEulerFunction(8));
        assertEquals(8, Math.calcEulerFunction(16));
        assertEquals(512, Math.calcEulerFunction(1024));
    }

    @Test
    public void testCalcEulerFunctionPrimePower() {
        assertEquals(6, Math.calcEulerFunction(9));
        assertEquals(18, Math.calcEulerFunction(27));
        assertEquals(100, Math.calcEulerFunction(125));
    }

    @Test
    public void testCalcEulerFunctionMultipleFactors() {
        assertEquals(48, Math.calcEulerFunction(210));
    }


    // ==================== GCD ====================

    @Test
    public void testGcd() {
        assertEquals(4, Math.gcd(64, 52));
    }

    @Test
    public void testGcdEqualNumbers() {
        assertEquals(12, Math.gcd(12, 12));
    }

    @Test
    public void testGcdOne() {
        assertEquals(1, Math.gcd(1, 12));
        assertEquals(1, Math.gcd(12, 1));
    }

    @Test
    public void testGcdCoprimeNumbers() {
        assertEquals(1, Math.gcd(17, 19));
        assertEquals(1, Math.gcd(8, 15));
    }

    @Test
    public void testGcdDivisibleNumbers() {
        assertEquals(5, Math.gcd(25, 5));
        assertEquals(12, Math.gcd(12, 144));
    }

    @Test
    public void testGcdFirstZero() {
        assertEquals(15, Math.gcd(0, 15));
    }

    @Test
    public void testGcdSecondZero() {
        assertEquals(15, Math.gcd(15, 0));
    }

    @Test
    public void testGcdBothZero() {
        assertEquals(0, Math.gcd(0, 0));
    }

    @Test
    public void testGcdReversedArguments() {
        assertEquals(4, Math.gcd(52, 64));
        assertEquals(Math.gcd(48, 36), Math.gcd(36, 48));
    }

    @Test
    public void testGcdLargeNumbers() {
        assertEquals(100000, Math.gcd(1000000, 900000));
    }

    @Test
    public void testGcdFibonacciNumbers() {
        assertEquals(1, Math.gcd(144, 233));
    }


    // ==================== Factorize ====================

    @Test
    public void testFactorize() {
        var expected = new ArrayList<Math.Factor>();
        expected.add(new Math.Factor(2, 2));
        expected.add(new Math.Factor(3, 1));

        assertEquals(expected, Math.factorize(12));
    }

    @Test
    public void testFactorizeOne() {
        assertTrue(Math.factorize(1).isEmpty());
    }

    @Test
    public void testFactorizeTwo() {
        var expected = List.of(new Math.Factor(2, 1));

        assertEquals(expected, Math.factorize(2));
    }

    @Test
    public void testFactorizePrimeNumber() {
        var expected = List.of(new Math.Factor(17, 1));

        assertEquals(expected, Math.factorize(17));
    }

    @Test
    public void testFactorizePowerOfTwo() {
        var expected = List.of(new Math.Factor(2, 10));

        assertEquals(expected, Math.factorize(1024));
    }

    @Test
    public void testFactorizePrimePower() {
        var expected = List.of(new Math.Factor(3, 4));

        assertEquals(expected, Math.factorize(81));
    }

    @Test
    public void testFactorizeMultipleFactors() {
        var expected = List.of(
                new Math.Factor(2, 3),
                new Math.Factor(3, 2),
                new Math.Factor(5, 1)
        );

        assertEquals(expected, Math.factorize(360));
    }

    @Test
    public void testFactorizeDistinctFactors() {
        var expected = List.of(
                new Math.Factor(2, 1),
                new Math.Factor(3, 1),
                new Math.Factor(5, 1),
                new Math.Factor(7, 1)
        );

        assertEquals(expected, Math.factorize(210));
    }

    @Test
    public void testFactorizeProductOfTwoPrimes() {
        var expected = List.of(
                new Math.Factor(17, 1),
                new Math.Factor(19, 1)
        );

        assertEquals(expected, Math.factorize(323));
    }

    @Test
    public void testFactorizePrimeSquare() {
        var expected = List.of(new Math.Factor(11, 2));

        assertEquals(expected, Math.factorize(121));
    }


    // ==================== IsPrime ====================

    @Test
    public void testIsPrime() {
        assertTrue(Math.isPrime(5));
        assertFalse(Math.isPrime(12));
    }

    @Test
    public void testIsPrimeNegativeNumbers() {
        assertFalse(Math.isPrime(-1));
        assertFalse(Math.isPrime(-17));
    }

    @Test
    public void testIsPrimeZero() {
        assertFalse(Math.isPrime(0));
    }

    @Test
    public void testIsPrimeOne() {
        assertFalse(Math.isPrime(1));
    }

    @Test
    public void testIsPrimeTwo() {
        assertTrue(Math.isPrime(2));
    }

    @Test
    public void testIsPrimeThree() {
        assertTrue(Math.isPrime(3));
    }

    @Test
    public void testIsPrimeEvenNumbers() {
        assertFalse(Math.isPrime(4));
        assertFalse(Math.isPrime(8));
        assertFalse(Math.isPrime(10));
        assertFalse(Math.isPrime(14));
        assertFalse(Math.isPrime(100));
    }

    @Test
    public void testIsPrimeOddCompositeNumbers() {
        assertFalse(Math.isPrime(9));
        assertFalse(Math.isPrime(15));
        assertFalse(Math.isPrime(21));
        assertFalse(Math.isPrime(35));
    }

    @Test
    public void testIsPrimePerfectSquares() {
        assertFalse(Math.isPrime(25));
        assertFalse(Math.isPrime(49));
        assertFalse(Math.isPrime(121));
    }

    @Test
    public void testIsPrimeSeveralPrimes() {
        assertTrue(Math.isPrime(7));
        assertTrue(Math.isPrime(11));
        assertTrue(Math.isPrime(17));
        assertTrue(Math.isPrime(97));
        assertTrue(Math.isPrime(101));
    }

    @Test
    public void testIsPrimeLargeNumbers() {
        assertTrue(Math.isPrime(104729));
        assertFalse(Math.isPrime(104730));
    }
}