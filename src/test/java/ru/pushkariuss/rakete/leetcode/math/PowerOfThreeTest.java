package ru.pushkariuss.rakete.leetcode.math;

import org.jspecify.annotations.NullMarked;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import org.junit.jupiter.params.support.ParameterDeclarations;

import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class PowerOfThreeTest {

    private PowerOfThree solution;

    @BeforeEach
    void setUp() {
        solution = new PowerOfThree();
    }

    @ParameterizedTest(name = "n = {0} -> expected true")
    @ArgumentsSource(PowerOfThreeArgumentsProvider.class)
    @DisplayName("Positive cases")
    void positiveCases(int n) {
        test(n, true);
    }

    @ParameterizedTest(name = "n = {0} -> expected false")
    @ValueSource(ints = {
            // not powers of 3 next to power of 3 (all are even)
            2, 4, 8, 10, 26, 28, 80, 82,
            // not powers of three next to max power of three 3^19
            1_162_261_466, 1_162_261_468,
            // not divisible by 3 even and odd
            100, 355,
            // powers of 3 multiplied by not 3
            54, /* 27*2 */ 567, /* 81*7 */
            // primes
            61, 619,
            // edge cases
            0, -1, Integer.MIN_VALUE, Integer.MAX_VALUE,
    })
    @DisplayName("Negative cases")
    void negativeCases(int n) {
        test(n, false);
    }

    private void test(int n, boolean expected) {
        assertEquals(expected, solution.isPowerOfThree(n));
        assertEquals(expected, solution.isPowerOfThreeIterative(n));
        assertEquals(expected, solution.isPowerOfThreeRecursive(n));
        assertEquals(expected, solution.isPowerOfThreeOptimized(n));
        assertEquals(expected, solution.isPowerOfThreeLog10(n));
        assertEquals(expected, solution.isPowerOfThreeLnWithEpsilon(n));
        assertEquals(expected, solution.isPowerOfThreeLnWithPow(n));
    }

    private static class PowerOfThreeArgumentsProvider implements ArgumentsProvider {
        @NullMarked
        public Stream<? extends Arguments> provideArguments(ParameterDeclarations parameters, ExtensionContext context) {
            return IntStream.rangeClosed(0, (int) (Math.log10(Integer.MAX_VALUE) / Math.log10(3)))
                    .mapToObj(i -> Arguments.of((int) Math.pow(3, i)));
        }
    }
}