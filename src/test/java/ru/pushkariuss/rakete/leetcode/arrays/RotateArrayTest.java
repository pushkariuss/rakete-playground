package ru.pushkariuss.rakete.leetcode.arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;
import ru.pushkariuss.rakete.leetcode.IntArrayConverter;

import static org.junit.jupiter.api.Assertions.*;

class RotateArrayTest {
    private RotateArray solution;

    @BeforeEach
    void setUp() {
        solution = new RotateArray();
    }

    @ParameterizedTest(name = "nums = {0}, k = {1} -> expected {2}")
    @CsvSource({
            "'1,2,3,4,5,6,7', 3, '5,6,7,1,2,3,4'",
            "'-1,-100,3,99', 2, '3,99,-1,-100'",

    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] nums,
                       int k,
                       @ConvertWith(IntArrayConverter.class) int[] expectedNums) {
        solution.rotate(nums, k);
        assertArrayEquals(expectedNums, nums);
    }
}