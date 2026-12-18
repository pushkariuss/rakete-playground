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
    @DisplayName("Standard and corner cases")
    void standardCases(int n, int expected) {
        assertEquals(expected, solution.climbStairs(n));
    }

}