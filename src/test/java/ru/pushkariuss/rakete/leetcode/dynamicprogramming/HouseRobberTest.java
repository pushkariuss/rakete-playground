package ru.pushkariuss.rakete.leetcode.dynamicprogramming;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class HouseRobberTest {
    private HouseRobber solution;

    @BeforeEach
    void setUp() {
        solution = new HouseRobber();
    }

    @ParameterizedTest(name = "nums = {0} -> expected {2} ({1})")
    @CsvSource({
            "'1,2,3,1', 4",
            "'2,7,9,3,1', 12",
            "'2,1,1,2', 4",
    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] nums, int expected) {
        assertEquals(expected, solution.rob(nums));
    }

    @Test
    @DisplayName("Edge cases")
    void edgeCases() {
        testInvalidInput(null);
        testInvalidInput(new int[0]);
        testInvalidInput(new int[]{-1,});
        testInvalidInput(new int[]{-1, -11, });
        testInvalidInput(new int[]{-1, -11, 62});
        testInvalidInput(new int[]{-1, -11, -62});
    }

    private void testInvalidInput(int[] nums) {
        assertThrows(
                IllegalArgumentException.class,
                () -> solution.rob(nums),
                "invalid input"
        );
    }
}