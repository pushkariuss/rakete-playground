package ru.pushkariuss.rakete.leetcode.dynamicprogramming;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;
import ru.pushkariuss.rakete.leetcode.IntArrayConverter;

import static org.junit.jupiter.api.Assertions.*;

class MaxSubarrayTest {

    private MaxSubarray solution;

    @BeforeEach
    void setUp() {
        solution = new MaxSubarray();
    }

    @ParameterizedTest(name = "nums = {0} -> expected {2} ({1})")
    @CsvSource({
            "'-2,1,-3,4,-1,2,1,-5,4', '4,-1,2,1', 6",
            "'1', '1', 1",
            "'5,4,-1,7,8', '5,4,-1,7,8', 23",
            "'5,4,-9,7,8', '7,8', 15",
            "'5,4,-10,7,8', '7,8', 15",
            "'-2,1', '1', 1",
            "'-2,-1', '-1', -1",
            "'-5,-1', '-1', -1",
            "'-5,-1,-3', '-1', -1",
            "'-1,-2,-3', '-1', -1",
            "'0,0,0', '0', 0",
            "'-10000,10000', '10000', 10000",
    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] nums,
                       String expectedSubarray,
                       int expected) {
        assertEquals(expected, solution.maxSubArray(nums));
    }

    @Test
    @DisplayName("Edge cases")
    void edgeCases() {
        testInvalidInput(null);
        testInvalidInput(new int[0]);
    }

    private void testInvalidInput(int[] nums) {
        var ex = assertThrows(
                IllegalArgumentException.class,
                () -> solution.maxSubArray(nums)
        );
        assertEquals("invalid input", ex.getMessage());
    }
}