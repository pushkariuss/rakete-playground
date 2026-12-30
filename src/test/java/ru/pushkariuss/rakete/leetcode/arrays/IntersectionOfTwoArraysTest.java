package ru.pushkariuss.rakete.leetcode.arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import ru.pushkariuss.rakete.leetcode.IntArrayConverter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.BiFunction;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class IntersectionOfTwoArraysTest {
    private static final int MAX_LENGTH = 1000;

    private IntersectionOfTwoArrays solution;

    @BeforeEach
    void setUp() {
        solution = new IntersectionOfTwoArrays();
    }

    @ParameterizedTest(name = "nums1 = {0}. nums2 = {1} -> expected {2}")
    @CsvSource({
            "'1,2', '1,1', '1'",
            "'99', '99', '99'",
            "'1,2,2,1', '2,2', '2,2'",
            "'4,9,5', '9,4,9,8,4', '4,9'",
            "'1,2,3', '4,5,6', ''",
            "'10,20', '1,5', ''"
    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] nums1,
                       @ConvertWith(IntArrayConverter.class) int[] nums2,
                       @ConvertWith(IntArrayConverter.class) int[] expected) {
        test(nums1, nums2, expected);
    }

    @ParameterizedTest(name = "Edge case #{index} -> expected {1}")
    @MethodSource("edgeCases")
    @DisplayName("Edge cases")
    void edgeCases(int[] nums1, int[] nums2, int[] expected) {
        test(nums1, nums2, expected);
    }

    @Test
    @DisplayName("Empty cases")
    void emptyCases() {
        final int[] nums = {1, 2, 3};
        final int[] empty = {};
        test(null, nums, empty);
        test(nums, null, empty);
        test(empty, nums, empty);
        test(nums, empty, empty);
        test(null, empty, empty);
        test(empty, null, empty);
        test(empty, empty, empty);
        test(null, null, empty);
    }

    private void test(int[] nums1, int[] nums2, int[] expected) {
        test(nums1, nums2, expected, solution::intersect);
        test(nums1, nums2, expected, solution::intersectWithSort);
        test(nums1, nums2, expected, solution::intersectWithMap);
    }

    private void test(int[] nums1, int[] nums2, int[] expected, BiFunction<int[], int[], int[]> solution) {
        final int[] copied1 = nums1 == null ? null : Arrays.copyOf(nums1, nums1.length);
        final int[] copied2 = nums2 == null ? null : Arrays.copyOf(nums2, nums2.length);
        assertArrayEquals(nums1, copied1);
        assertArrayEquals(nums2, copied2);

        final int[] actual = solution.apply(copied1, copied2);
        Arrays.sort(expected);
        Arrays.sort(actual);
        assertArrayEquals(expected, actual);
    }


    private static Stream<Object[]> edgeCases() {
        return Stream.of(
                new Object[]{bigArray(), bigArray(), bigArray()},
                new Object[]{new int[]{0, 999, 1000}, new int[]{1000, 999, 998, 0}, new int[]{0, 999, 1000}}
        );
    }

    private static int[] bigArray() {
        final List<Integer> list = new ArrayList<>();
        for (int i = 0; i < MAX_LENGTH; i++) {
            list.add(i);
        }
        Collections.shuffle(list);
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

}