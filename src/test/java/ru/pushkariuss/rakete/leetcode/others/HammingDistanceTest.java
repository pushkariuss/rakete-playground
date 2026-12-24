package ru.pushkariuss.rakete.leetcode.others;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class HammingDistanceTest {
    private HammingDistance solution;

    @BeforeEach
    void setUp() {
        solution = new HammingDistance();
    }

    @ParameterizedTest(name = "x = {0}, y = {1} -> expected {2}")
    @CsvSource({
            "1, 4, 2",
            "3, 1, 1",
            "0, 0, 0",
            "42, 42, 0",
            "-942, -942, 0",
            "4, 1, 2",
            "1, 4, 2",
            Integer.MAX_VALUE + ", " + Integer.MAX_VALUE + ", 0",
            "0, 2, 1",
            "-1, 0, 32",
            "-1, 0, 32",
            Integer.MAX_VALUE + ", " + Integer.MIN_VALUE + ", 32",
    })
    @DisplayName("Standard cases")
    void standardCases(int x, int y, int expected) {
        assertEquals(expected, solution.hammingDistance(x, y));
    }
}