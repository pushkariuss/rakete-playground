package ru.pushkariuss.rakete.leetcode.others;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ReverseBitsTest {
    private ReverseBits solution;

    @BeforeEach
    void setUp() {
        solution = new ReverseBits();
    }

    @ParameterizedTest(name = "n = {0} -> expected {1}")
    @CsvSource({
            "0, 0",
            "-1, -1",
            "43261596, 964176192",
            "964176192, 43261596",
            "2147483644, 1073741822",
            "1073741822, 2147483644",
            "1, " + Integer.MIN_VALUE,
            Integer.MIN_VALUE + ", 1",
            Integer.MAX_VALUE + ", -2",
            "-2, " + Integer.MAX_VALUE,
    })
    @DisplayName("Standard cases")
    void standardCases(int n, int expected) {
        test(n, expected);
    }

    private void test(int n, int expected) {
        assertEquals(expected, solution.reverseBits(n));
        assertEquals(expected, solution.reversePrecalculated(n));
        assertEquals(expected, solution.reverseBitByBit(n));
    }
}