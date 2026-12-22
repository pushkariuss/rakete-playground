package ru.pushkariuss.rakete.leetcode.math;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CountPrimesTest {
    private CountPrimes solution;

    @BeforeEach
    void setUp() {
        solution = new CountPrimes();
    }

    @ParameterizedTest(name = "n = {0} -> expected {1}")
    @CsvSource({
            "-1, 0",
            "0, 0",
            "1, 0",
            "2, 0",
            "3, 1",
            "4, 2",
            "8, 4",
            "10, 4",
            "100, 25",
            "1000, 168",
            "1000000, 78498",
            "10000000, 664579",
            "100000000, 5761455",
    })
    @DisplayName("Standard cases")
    void standardCases(int n, int expected) {
        assertEquals(expected, solution.countPrimes(n));
    }
}