package ru.pushkariuss.rakete.leetcode.arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import ru.pushkariuss.rakete.leetcode.IntArrayConverter;

import java.util.Arrays;
import java.util.Random;
import java.util.function.BiConsumer;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class RotateArrayTest {
    private static final int MAX_LENGTH = 100000;

    private RotateArray solution;

    @BeforeEach
    void setUp() {
        solution = new RotateArray();
    }

    @ParameterizedTest(name = "nums = {0}, k = {1} -> expected {2}")
    @CsvSource({
            // single element
            "'2', 0, '2'",
            "'2', 1, '2'",
            "'2', 2, '2'",
            "'2', 3, '2'",
            "'2', 1000, '2'",
            // same elements
            "'3,3,3', 0, '3,3,3'",
            "'3,3,3', 1, '3,3,3'",
            "'3,3,3', 2, '3,3,3'",
            "'3,3,3', 3, '3,3,3'",
            "'3,3,3', 100, '3,3,3'",
            "'3,3,3', 87, '3,3,3'",
            "'3,3,3', 5, '3,3,3'",
            // min and max int
            "'" + Integer.MAX_VALUE + "," + Integer.MIN_VALUE + ",0', 1, '0," + Integer.MAX_VALUE + "," + Integer.MIN_VALUE + "'",
            // length is prime
            "'8,53,-90,5,39', 0,   '8,53,-90,5,39'",
            "'8,53,-90,5,39', 1,   '39,8,53,-90,5'",
            "'8,53,-90,5,39', 2,   '5,39,8,53,-90'",
            "'8,53,-90,5,39', 3,   '-90,5,39,8,53'",
            "'8,53,-90,5,39', 4,   '53,-90,5,39,8'",
            "'8,53,-90,5,39', 5,   '8,53,-90,5,39'",   // 0
            "'8,53,-90,5,39', 556, '39,8,53,-90,5'",   // 1
            "'8,53,-90,5,39', 52,  '5,39,8,53,-90'",   // 2
            "'8,53,-90,5,39', 38,  '-90,5,39,8,53'",   // 3
            "'8,53,-90,5,39', 184, '53,-90,5,39,8'",   // 4
            // length is odd not prime
            "'1,2,3,4,5,6,7,8,9', 0,   '1,2,3,4,5,6,7,8,9'",
            "'1,2,3,4,5,6,7,8,9', 1,   '9,1,2,3,4,5,6,7,8'",
            "'1,2,3,4,5,6,7,8,9', 2,   '8,9,1,2,3,4,5,6,7'",
            "'1,2,3,4,5,6,7,8,9', 3,   '7,8,9,1,2,3,4,5,6'",
            "'1,2,3,4,5,6,7,8,9', 4,   '6,7,8,9,1,2,3,4,5'",
            "'1,2,3,4,5,6,7,8,9', 5,   '5,6,7,8,9,1,2,3,4'",
            "'1,2,3,4,5,6,7,8,9', 6,   '4,5,6,7,8,9,1,2,3'",
            "'1,2,3,4,5,6,7,8,9', 7,   '3,4,5,6,7,8,9,1,2'",
            "'1,2,3,4,5,6,7,8,9', 8,   '2,3,4,5,6,7,8,9,1'",
            "'1,2,3,4,5,6,7,8,9', 9,   '1,2,3,4,5,6,7,8,9'",  // 0
            "'1,2,3,4,5,6,7,8,9', 10,  '9,1,2,3,4,5,6,7,8'",  // 1
            "'1,2,3,4,5,6,7,8,9', 245, '8,9,1,2,3,4,5,6,7'",  // 2
            "'1,2,3,4,5,6,7,8,9', 102, '7,8,9,1,2,3,4,5,6'",  // 3
            "'1,2,3,4,5,6,7,8,9', 40,  '6,7,8,9,1,2,3,4,5'",  // 4
            "'1,2,3,4,5,6,7,8,9', 95,  '5,6,7,8,9,1,2,3,4'",  // 5
            "'1,2,3,4,5,6,7,8,9', 87,  '4,5,6,7,8,9,1,2,3'",  // 6
            "'1,2,3,4,5,6,7,8,9', 16,  '3,4,5,6,7,8,9,1,2'",  // 7
            "'1,2,3,4,5,6,7,8,9', 899, '2,3,4,5,6,7,8,9,1'",  // 8
            // length is even
            "'-95,-100,3,99,76,-34', 0,   '-95,-100,3,99,76,-34'",
            "'-95,-100,3,99,76,-34', 1,   '-34,-95,-100,3,99,76'",
            "'-95,-100,3,99,76,-34', 2,   '76,-34,-95,-100,3,99'",
            "'-95,-100,3,99,76,-34', 3,   '99,76,-34,-95,-100,3'",
            "'-95,-100,3,99,76,-34', 4,   '3,99,76,-34,-95,-100'",
            "'-95,-100,3,99,76,-34', 5,   '-100,3,99,76,-34,-95'",
            "'-95,-100,3,99,76,-34', 6,   '-95,-100,3,99,76,-34'",  // 0
            "'-95,-100,3,99,76,-34', 37,  '-34,-95,-100,3,99,76'",  // 1
            "'-95,-100,3,99,76,-34', 218, '76,-34,-95,-100,3,99'",  // 2
            "'-95,-100,3,99,76,-34', 15,  '99,76,-34,-95,-100,3'",  // 3
            "'-95,-100,3,99,76,-34', 94,  '3,99,76,-34,-95,-100'",  // 4
            "'-95,-100,3,99,76,-34', 59,  '-100,3,99,76,-34,-95'",  // 5

    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] nums,
                       int k,
                       @ConvertWith(IntArrayConverter.class) int[] expectedNums) {
        test(nums, k, expectedNums);
    }

    @ParameterizedTest(name = "n = {0}")
    @MethodSource("maxLengthCasesLight")
    @DisplayName("Max length cases (light)")
    void maxLengthCasesLight(int k) {
        testMaxLengthCases(k);
    }

    @Disabled("long run test case")
    @ParameterizedTest(name = "n = {0}")
    @MethodSource("maxLengthCases")
    @DisplayName("Max length cases")
    void maxLengthCases(int k) {
        testMaxLengthCases(k);
    }

    @Test
    @DisplayName("Empty cases")
    void emptyCases() {
        test(new int[0], 1, new int[0]);
        test(null, 1, null);
    }

    private void testMaxLengthCases(int k) {
        final Random random = new Random();
        final int[] nums = new int[MAX_LENGTH];
        Arrays.setAll(nums, i -> random.nextInt());
        final int[] expected = new int[MAX_LENGTH];
        System.arraycopy(nums, 0, expected, k, nums.length - k);
        System.arraycopy(nums, nums.length - k, expected, 0, k);

        test(nums, k, expected);
    }

    private void test(int[] nums, int k, int[] expectedNums) {
        test(nums, k, expectedNums, solution::rotate);
        test(nums, k, expectedNums, solution::rotateInPlaceWithSwaps);
        test(nums, k, expectedNums, solution::rotateInPlaceWithReversions);
        test(nums, k, expectedNums, solution::rotateWithTheSecondArray);
    }

    private void test(int[] nums, int k, int[] expectedNums, BiConsumer<int[], Integer> solution) {
        final int[] copied = nums == null ? null : Arrays.copyOf(nums, nums.length);
        assertArrayEquals(nums, copied);
        solution.accept(copied, k);
        assertArrayEquals(expectedNums, copied);
    }

    private static IntStream maxLengthCases() {
        return IntStream.rangeClosed(0, MAX_LENGTH);
    }

    private static IntStream maxLengthCasesLight() {
        return IntStream.of(
                0, // zero shift
                1,      // minimal shift
                2,      // small prime divider: 50 000 cycles 2 elements each
                3,      // coprime with 100 000: one cycle with 3-places hops
                5,      // second prime divider: 20 000 cycles 5 elements each
                7919,   // big prime (coprime with 100 000)
                50_000, // exactly half: 50 000
                99_999, // n - 1 shift
                100_000 // full shift (equal to 0)
        );
    }
}