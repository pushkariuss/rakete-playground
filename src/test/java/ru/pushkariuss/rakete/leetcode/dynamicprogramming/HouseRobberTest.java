package ru.pushkariuss.rakete.leetcode.dynamicprogramming;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;
import ru.pushkariuss.rakete.leetcode.IntArrayConverter;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class HouseRobberTest {
    private HouseRobber solution;

    @BeforeEach
    void setUp() {
        solution = new HouseRobber();
    }

    @ParameterizedTest(name = "nums = {0} -> expected {1}")
    @CsvSource({
            "'1,2,3,1', 4",
            "'2,7,9,3,1', 12",
            "'2,1,1,2', 4",
            "'10, 1, 1, 10, 1, 1, 10', 30",
            "'10', 10",
            "'10,20', 20",
            "'20,10', 20",
            "'0,0,0', 0",
            "'0,0,0,0', 0",
            "'0,0,400,0', 400",
    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] nums, int expected) {
        assertEquals(expected, solution.rob(nums));
    }

    @Test
    void longStreet() {
        final int[] nums = new int[100];
        Arrays.fill(nums, 400);
        assertEquals(20000, solution.rob(nums));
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
        var ex = assertThrows(
                IllegalArgumentException.class,
                () -> solution.rob(nums)
        );
        assertEquals("invalid input", ex.getMessage());
    }
}