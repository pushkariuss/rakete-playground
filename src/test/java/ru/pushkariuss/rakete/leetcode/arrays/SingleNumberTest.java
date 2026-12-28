package ru.pushkariuss.rakete.leetcode.arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import ru.pushkariuss.rakete.leetcode.IntArrayConverter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class SingleNumberTest {

    private static final int MAX_LENGTH = 30000;
    private static final int SINGLE_NUM = -93;

    private SingleNumber solution;

    @BeforeEach
    void setUp() {
        solution = new SingleNumber();
    }

    @ParameterizedTest(name = "nums = {0} -> expected {1}")
    @CsvSource({
            "'1', 1",
            "'2,2,1', 1",
            "'4,1,2,1,2', 4",
            "'6,0,2,5,2', 0",
    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] nums, int expected) {
        test(nums, expected);
    }

    @ParameterizedTest(name = "Edge case #{index} -> expected {1}")
    @MethodSource("edgeCases")
    @DisplayName("Edge cases")
    void edgeCases(int[] nums, int expected) {
        test(nums, expected);
    }

    @ParameterizedTest(name = "nums = {0} -> exception")
    @NullAndEmptySource
    @DisplayName("Empty cases")
    void emptyCases(int[] nums) {
        testInvalid(nums, solution::singleNumber);
        testInvalid(nums, solution::singleNumberWithAdditionalMemory);
        testInvalid(nums, solution::singleNumberXor);
    }

    private void test(int[] nums, int expected) {
        test(nums, expected, solution::singleNumber);
        test(nums, expected, solution::singleNumberWithAdditionalMemory);
        test(nums, expected, solution::singleNumberXor);
    }

    private void test(int[] nums, int expected, Function<int[], Integer> solution) {
        final int[] copied = nums == null ? null : Arrays.copyOf(nums, nums.length);
        assertArrayEquals(nums, copied);
        assertEquals(expected, solution.apply(copied));
    }

    private void testInvalid(int[] nums, Function<int[], Integer> solution) {
        final int[] copied = nums == null ? null : Arrays.copyOf(nums, nums.length);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> solution.apply(copied));
        assertEquals("invalid input", ex.getMessage());
    }

    private static Stream<Object[]> edgeCases() {
        final int[] nums = new int[MAX_LENGTH - 1];
        Arrays.setAll(nums, (n) -> n + 1);
        for (int i = 1; i < nums.length - 1; i += 2) {
            nums[i] = nums[i - 1];
        }
        nums[nums.length - 1] = SINGLE_NUM;
        final List<Integer> list = new ArrayList<>();
        Arrays.stream(nums).forEach(list::add);
        Collections.shuffle(list);
        return Stream.of(
                new Object[]{list.stream().mapToInt(Integer::intValue).toArray(), SINGLE_NUM},
                new Object[]{new int[]{-30000, 7, 7, -30000, 30000}, 30000}
        );
    }
}