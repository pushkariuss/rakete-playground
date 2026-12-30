package ru.pushkariuss.rakete.leetcode.arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import ru.pushkariuss.rakete.leetcode.IntArrayConverter;

import java.util.Arrays;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class PlusOneTest {
    private PlusOne solution;

    @BeforeEach
    void setUp() {
        solution = new PlusOne();
    }

    @ParameterizedTest(name = "digits = {0} -> expected {1}")
    @CsvSource({
            "'1,2,3', '1,2,4'",
            "'4,3,2,1', '4,3,2,2'",
            "'1,2,9', '1,3,0'",
            "'1,9,9', '2,0,0'",
            "'9,9,9,9', '1,0,0,0,0'",
            "'9,9', '1,0,0'",
            "'9', '1,0'",
            "'0', '1'"
    })
    @DisplayName("Standard and carry cases")
    void standardAndCarryCases(@ConvertWith(IntArrayConverter.class) int[] digits,
                               @ConvertWith(IntArrayConverter.class) int[] expected) {
        test(digits, expected);
    }

    @ParameterizedTest(name = "Edge case #{index}")
    @MethodSource("edgeCases")
    @DisplayName("Maximum length cases")
    void edgeCases(int[] digits, int[] expected) {
        test(digits, expected);
    }

    @Test
    @DisplayName("Empty array")
    void emptyArray() {
        assertArrayEquals(new int[]{1}, solution.plusOne(new int[0]));
        assertArrayEquals(new int[]{1}, solution.plusOne(null));
    }

    private void test(int[] digits, int[] expected) {
        final int[] copied = Arrays.copyOf(digits, digits.length);
        assertArrayEquals(expected, solution.plusOne(copied));
    }

    private static Stream<Object[]> edgeCases() {
        final int[] allNines = new int[100];
        Arrays.fill(allNines, 9);
        final int[] expanded = new int[101];
        expanded[0] = 1;

        return Stream.of(
                new Object[]{allNines, expanded},
                new Object[]{new int[]{8, 9, 9, 9, 9}, new int[]{9, 0, 0, 0, 0}}
        );
    }
}
