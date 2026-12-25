package ru.pushkariuss.rakete.leetcode.arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;
import ru.pushkariuss.rakete.leetcode.IntArrayConverter;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicatesFromSortedArrayTest {
    private RemoveDuplicatesFromSortedArray solution;

    @BeforeEach
    void setUp() {
        solution = new RemoveDuplicatesFromSortedArray();
    }

    @ParameterizedTest(name = "nums = {0} -> expected {1}")
    @CsvSource({
            "'1', 1, '1'",
            "'1,1,2', 2, '1,2'",
            "'0,0,1,1,1,2,2,3,3,4', 5, '0,1,2,3,4'",
            "'1,2,3,4,5', 5, '1,2,3,4,5'",
            "'7,7,7,7', 1, '7'",
            "'-100,-100,-1,0,0,100,100', 4, '-100,-1,0,100'",
    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] nums,
                       int expectedK,
                       @ConvertWith(IntArrayConverter.class) int[] expectedNums) {
        assertEquals(expectedK, solution.removeDuplicates(nums));
        assertArrayEquals(expectedNums, Arrays.copyOfRange(nums, 0, expectedK));
    }
}