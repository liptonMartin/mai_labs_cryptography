package diffiehelman;

import diffiehellman.PrimitiveRootOfUnityGenerator;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class PrimitiveRootOfUnityGeneratorTest {

    private void assertRoots(int mod, int... expected) {
        var result = PrimitiveRootOfUnityGenerator.generate(mod);

        Arrays.sort(result);
        Arrays.sort(expected);

        assertArrayEquals(
                "mod=" + mod,
                expected,
                result
        );
    }


    // ==================== Special Cases ====================

    @Test
    public void testGenerateMod2() {
        assertRoots(2, 1);
    }

    @Test
    public void testGenerateMod4() {
        assertRoots(4, 3);
    }


    // ==================== Prime Numbers ====================

    @Test
    public void testGenerateMod3() {
        assertRoots(3, 2);
    }

    @Test
    public void testGenerateMod5() {
        assertRoots(5, 2, 3);
    }

    @Test
    public void testGenerateMod7() {
        assertRoots(7, 3, 5);
    }

    @Test
    public void testGenerateMod11() {
        assertRoots(11, 2, 6, 7, 8);
    }

    @Test
    public void testGenerateMod13() {
        assertRoots(13, 2, 6, 7, 11);
    }

    @Test
    public void testGenerateMod17() {
        assertRoots(17, 3, 5, 6, 7, 10, 11, 12, 14);
    }


    // ==================== Prime Powers ====================

    @Test
    public void testGenerateMod9() {
        assertRoots(9, 2, 5);
    }

    @Test
    public void testGenerateMod25() {
        assertRoots(25, 2, 3, 8, 12, 13, 17, 22, 23);
    }

    @Test
    public void testGenerateMod27() {
        assertRoots(27, 2, 5, 11, 14, 20, 23);
    }


    // ==================== Twice Prime Powers ====================

    @Test
    public void testGenerateMod6() {
        assertRoots(6, 5);
    }

    @Test
    public void testGenerateMod10() {
        assertRoots(10, 3, 7);
    }

    @Test
    public void testGenerateMod14() {
        assertRoots(14, 3, 5);
    }

    @Test
    public void testGenerateMod18() {
        assertRoots(18, 5, 11);
    }

    @Test
    public void testGenerateMod50() {
        assertRoots(50, 3, 13, 17, 23, 27, 33, 37, 47);
    }


    // ==================== Unsupported Modules ====================

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateNegativeMod() {
        PrimitiveRootOfUnityGenerator.generate(-7);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod0() {
        PrimitiveRootOfUnityGenerator.generate(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod1() {
        PrimitiveRootOfUnityGenerator.generate(1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod8() {
        PrimitiveRootOfUnityGenerator.generate(8);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod12() {
        PrimitiveRootOfUnityGenerator.generate(12);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod15() {
        PrimitiveRootOfUnityGenerator.generate(15);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod16() {
        PrimitiveRootOfUnityGenerator.generate(16);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod20() {
        PrimitiveRootOfUnityGenerator.generate(20);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod24() {
        PrimitiveRootOfUnityGenerator.generate(24);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod30() {
        PrimitiveRootOfUnityGenerator.generate(30);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod36() {
        PrimitiveRootOfUnityGenerator.generate(36);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod45() {
        PrimitiveRootOfUnityGenerator.generate(45);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateMod64() {
        PrimitiveRootOfUnityGenerator.generate(64);
    }
}