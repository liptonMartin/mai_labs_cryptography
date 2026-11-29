package diffiehelman;

import diffiehellman.PrimitiveRootOfUnityGenerator;
import org.junit.Test;

import java.math.BigInteger;
import java.util.Arrays;

import static java.math.BigInteger.valueOf;
import static org.junit.Assert.assertEquals;

public class PrimitiveRootOfUnityGeneratorTest {

    private void assertRoots(BigInteger mod, long... expected) {
        var expectedRoots = Arrays.stream(expected).mapToObj(BigInteger::valueOf).sorted().toList();
        var actualRoots = PrimitiveRootOfUnityGenerator.generate(mod).stream().sorted().toList();

        assertEquals("mod=" + mod, expectedRoots, actualRoots);
    }


    // ==================== Special Cases ====================

    @Test
    public void testGenerateMod2() {
        assertRoots(valueOf(2), 1);
    }

    @Test
    public void testGenerateMod4() {
        assertRoots(valueOf(4), 3);
    }


    // ==================== Prime Numbers ====================

    @Test
    public void testGenerateMod3() {
        assertRoots(valueOf(3), 2);
    }

    @Test
    public void testGenerateMod5() {
        assertRoots(valueOf(5), 2, 3);
    }

    @Test
    public void testGenerateMod7() {
        assertRoots(valueOf(7), 3, 5);
    }

    @Test
    public void testGenerateMod11() {
        assertRoots(valueOf(11), 2, 6, 7, 8);
    }

    @Test
    public void testGenerateMod13() {
        assertRoots(valueOf(13), 2, 6, 7, 11);
    }

    @Test
    public void testGenerateMod17() {
        assertRoots(valueOf(17), 3, 5, 6, 7, 10, 11, 12, 14);
    }


    // ==================== Prime Powers ====================

    @Test
    public void testGenerateMod9() {
        assertRoots(valueOf(9), 2, 5);
    }

    @Test
    public void testGenerateMod25() {
        assertRoots(valueOf(25), 2, 3, 8, 12, 13, 17, 22, 23);
    }

    @Test
    public void testGenerateMod27() {
        assertRoots(valueOf(27), 2, 5, 11, 14, 20, 23);
    }


    // ==================== Twice Prime Powers ====================

    @Test
    public void testGenerateMod6() {
        assertRoots(valueOf(6), 5);
    }

    @Test
    public void testGenerateMod10() {
        assertRoots(valueOf(10), 3, 7);
    }

    @Test
    public void testGenerateMod14() {
        assertRoots(valueOf(14), 3, 5);
    }

    @Test
    public void testGenerateMod18() {
        assertRoots(valueOf(18), 5, 11);
    }

    @Test
    public void testGenerateMod50() {
        assertRoots(valueOf(50), 3, 13, 17, 23, 27, 33, 37, 47);
    }


    // ==================== Unsupported Modules ====================

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateNegativeMod() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(-7));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod0() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod1() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod8() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(8));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod12() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(12));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod15() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(15));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod16() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(16));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod20() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(20));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod24() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(24));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod30() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(30));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod36() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(36));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod45() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(45));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod64() {
        PrimitiveRootOfUnityGenerator.generate(valueOf(64));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateUnsupportedModBeyondLongRange() {
        PrimitiveRootOfUnityGenerator.generate(BigInteger.TWO.pow(100));
    }
}
