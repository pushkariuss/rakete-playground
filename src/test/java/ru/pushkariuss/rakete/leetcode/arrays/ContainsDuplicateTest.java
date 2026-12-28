package ru.pushkariuss.rakete.leetcode.arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import ru.pushkariuss.rakete.leetcode.IntArrayConverter;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ContainsDuplicateTest {

    private static final int MAX_LENGTH = 100000;

    private ContainsDuplicate solution;

    @BeforeEach
    void setUp() {
        solution = new ContainsDuplicate();
    }

    @ParameterizedTest(name = "nums = {0} -> expected {1}")
    @CsvSource({
            "'1', false",
            "'1,2,3,1', true",
            "'1,2,3,4', false",
            "'1,2,3,4', false",
            "'1,1,1,3,3,4,3,2,4,2', true",
            "'1,1,1,1,1,1,1,1', true",
            "'-9,5,42,2178,-8,-2184,-9,332', true",
    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] nums, boolean expected) {
        test(nums, expected);
    }

    @ParameterizedTest(name = "nums = {0} -> expected {1}")
    @MethodSource("edgeCases")
    @DisplayName("Edge cases")
    void edgeCases(int[] nums, boolean expected) {
        test(nums, expected);
    }

    @ParameterizedTest(name = "nums = {0} -> expected false")
    @NullAndEmptySource
    @DisplayName("Empty cases")
    void emptyCases(int[] nums) {
        test(nums, false);
    }

    private static Stream<Object[]> edgeCases() {
        final int[] numsWithDupesAtTheBeginning = new int[MAX_LENGTH];
        Arrays.setAll(numsWithDupesAtTheBeginning, (n) -> n + 1);
        numsWithDupesAtTheBeginning[1] = numsWithDupesAtTheBeginning[0];

        final int[] numsWithDupesAtTheEnd = new int[MAX_LENGTH];
        Arrays.setAll(numsWithDupesAtTheEnd, (n) -> n + 1);
        numsWithDupesAtTheEnd[MAX_LENGTH - 1] = numsWithDupesAtTheEnd[0];

        final int[] numsWithDupesInTheMiddle = new int[MAX_LENGTH];
        Arrays.setAll(numsWithDupesInTheMiddle, (n) -> n + 1);
        numsWithDupesInTheMiddle[MAX_LENGTH / 2] = numsWithDupesInTheMiddle[0];

        final int[] numsWithoutDupes = new int[MAX_LENGTH];
        Arrays.setAll(numsWithoutDupes, (n) -> n + 1);
        return Stream.of(
                new Object[]{numsWithDupesAtTheBeginning, true},
                new Object[]{numsWithDupesAtTheEnd, true},
                new Object[]{numsWithDupesInTheMiddle, true},
                new Object[]{numsWithoutDupes, false},
                new Object[]{new int[]{1}, false},
                new Object[]{new int[]{1000000000, 0, -1000000000}, false},
                new Object[]{new int[]{1000000000, -1000000000, -1000000000}, true},
                new Object[]{new int[]{-1000000000, 7, -1000000000}, true},
                new Object[]{new int[]{1000000000, 1000000000, 53}, true}
        );
    }

    private void test(int[] nums, boolean expected) {
        test(nums, expected, solution::containsDuplicate);
        test(nums, expected, solution::containsDuplicateLinearWithAdditionalMemory);
        test(nums, expected, solution::containsDuplicateLogarithmicWithSorting);
        test(nums, expected, solution::containsDuplicateQuadratic);
    }

    private void test(int[] nums, boolean expected, Function<int[], Boolean> solution) {
        final int[] copied = nums == null ? null : Arrays.copyOf(nums, nums.length);
        assertArrayEquals(nums, copied);
        assertEquals(expected, solution.apply(copied));
    }

}