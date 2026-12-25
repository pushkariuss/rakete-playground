package ru.pushkariuss.rakete.leetcode.others;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class MissingNumberTest {
    private MissingNumber solution;

    @BeforeEach
    void setUp() {
        solution = new MissingNumber();
    }

    @ParameterizedTest(name = "nums.length = {0}, missing num = {1} -> expected {1}")
    @CsvSource({
            "1, 0",
            "1, 1",
            "3, 2",
            "2, 2",
            "9, 8",
            "16, 0",
            "10000, 0",
            "10000, 1",
            "10000, 10000",
    })
    @DisplayName("Standard cases")
    void standardCases(int length, int expected) {
        test(createNums(length, expected), expected);
    }

    private void test(int[] nums, int expected) {
        assertEquals(expected, solution.missingNumber(nums));
        assertEquals(expected, solution.missingNumberGauss(nums));
        assertEquals(expected, solution.missingNumberSubtract(nums));
        assertEquals(expected, solution.missingNumberXor(nums));

        // changes input array so needs to be called at last
        assertEquals(expected, solution.missingNumberSorting(nums));
    }

    private static int[] createNums(int length, int missing) {
        List<Integer> nums = new ArrayList<>(length);
        for (int i = 0; i <= length; i++) {
            if (i != missing) {
                nums.add(i);
            }
        }
        Collections.shuffle(nums);
        return nums.stream().mapToInt(Integer::intValue).toArray();
    }
}