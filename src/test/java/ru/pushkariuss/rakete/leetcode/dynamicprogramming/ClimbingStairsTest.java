package ru.pushkariuss.rakete.leetcode.dynamicprogramming;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ClimbingStairsTest {

    private ClimbingStairs solution;

    @BeforeEach
    void setUp() {
        solution = new ClimbingStairs();
    }

    @ParameterizedTest(name = "n = {0} -> expected {1}")
    @CsvSource({
            "2, 2",
            "3, 3",
            "4, 5",
            "5, 8",
            "45, 1836311903",
    })
    @DisplayName("Standard cases in range [1, 45]")
    void standardCases(int n, int expected) {
        assertEquals(expected, solution.climbStairs(n));
    }

    @ParameterizedTest(name = "n = {0} -> expected exception")
    @CsvSource({
            "-1",
            "" + Integer.MIN_VALUE,
            "" + Integer.MAX_VALUE,
            "0",
            "46"
    })
    @DisplayName("Invalid input cases")
    void invalidInputCases(int n) {
        assertThrows(
                IllegalArgumentException.class,
                () -> solution.climbStairs(n),
                "stairs count \"n\" should be between 1 and 45 (inclusive)"
        );
    }

}