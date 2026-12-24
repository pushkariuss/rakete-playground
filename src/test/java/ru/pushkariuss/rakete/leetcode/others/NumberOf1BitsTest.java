package ru.pushkariuss.rakete.leetcode.others;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class NumberOf1BitsTest {
    private NumberOf1Bits solution;

    @BeforeEach
    void setUp() {
        solution = new NumberOf1Bits();
    }

    @ParameterizedTest(name = "n = {0} -> expected {1}")
    @CsvSource({
            // positives
            "11, 3",
            "140, 3",
            // negatives
            "-500, 25",
            "-71771289, 22",
            // edge
            "0, 0",
            "1, 1",
            "-1, 32",
            "254, 7",
            "255, 8",
            "256, 1",
            "65534, 15",
            "65535, 16",
            "65536, 1",
            "16777214, 23",
            "16777215, 24",
            "16777216, 1",
            "-255, 25",
            "-256, 24",
            "-257, 31",
            "-65535, 17",
            "-65536, 16",
            "-65537, 31",
            "-16777215, 9",
            "-16777216, 8",
            "-16777217, 31",
            Integer.MAX_VALUE + ", 31",
            Integer.MIN_VALUE + ", 1",
    })
    @DisplayName("Standard cases")
    void standardCases(int n, int expected) {
        test(n, expected);
    }

    private void test(int n, int expected) {
        assertEquals(expected, solution.hammingWeight(n));
        assertEquals(expected, solution.hammingWeightShifts(n));
        assertEquals(expected, solution.hammingWeightShiftsTrivialBytesCount(n));
        assertEquals(expected, solution.hammingWeightKernighan(n));
        assertEquals(expected, solution.hammingWeightByteBits(n));
    }
}