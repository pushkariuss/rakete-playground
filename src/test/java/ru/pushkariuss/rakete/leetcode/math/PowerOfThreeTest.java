package ru.pushkariuss.rakete.leetcode.math;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class PowerOfThreeTest {

    private PowerOfThree solution;

    @BeforeEach
    void setUp() {
        solution = new PowerOfThree();
    }

    @Test
    @DisplayName("Positive cases")
    void positiveCases() {
        for (long n = 1; n <= (long) Integer.MAX_VALUE; n *= 3) {
            test((int) n, true);
        }
    }

    @ParameterizedTest(name = "n = {0} -> expected {1}")
    @CsvSource({
            // not powers of 3 next to power of 3
            "2, false",
            "4, false",
            "8, false",
            "10, false",
            "26, false",
            "28, false",
            "80, false",
            "82, false",
            // not divisible by 3 even and odd
            "100, false",
            "355, false",
            // powers of 3 multiplied by not 3
            "54, false", // 27*2
            "567, false", // 81*7
            // primes
            "61, false",
            "619, false",
            // edge cases
            "0, false",
            "-1, false",
            Integer.MIN_VALUE + ", false",
            Integer.MAX_VALUE + ", false",
    })
    @DisplayName("Negative cases")
    void negativeCases(int n, boolean expected) {
        test(n, expected);
    }

    private void test(int n, boolean expected) {
        assertEquals(expected, solution.isPowerOfThree(n));
        assertEquals(expected, solution.isPowerOfThreeIterative(n));
        assertEquals(expected, solution.isPowerOfThreeRecursive(n));
//        assertEquals(expected, solution.isPowerOfThreeOptimized(n));
    }
}