package ru.pushkariuss.rakete.leetcode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.converter.SimpleArgumentConverter;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;
import java.util.function.IntFunction;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LongestCommonPrefixTest {

    private LongestCommonPrefix solution;

    @BeforeEach
    void setUp() {
        solution = new LongestCommonPrefix();
    }

    @ParameterizedTest(name = "strs=\"{0}\" -> expected {1}")
    @CsvSource({
            "'flower,flow,flight',fl",
            "'dog,racecar,car',''",
            "'a',a",
            "'reflower,flow,flight',''",
            "'a,',''",
            "'ca1,ca2,dog,doracecar',''",
    })
    @DisplayName("Standard and corner cases")
    void testLcpCases(@ConvertWith(StringArrayConverter.class) String[] strs, String expected) {
        assertEquals(expected, solution.longestCommonPrefix(strs));
    }

    @Test
    @DisplayName("Empty strings and null")
    void testNullAndEmptyStrings() {
        assertEquals("", solution.longestCommonPrefix(null));
        assertEquals("", solution.longestCommonPrefix(new String[0]));
        assertEquals("", solution.longestCommonPrefix(new String[]{null}));
        assertEquals("", solution.longestCommonPrefix(new String[]{""}));
        assertEquals("", solution.longestCommonPrefix(new String[]{"", null}));
        assertEquals("", solution.longestCommonPrefix(new String[]{"a", null}));
        assertEquals("", solution.longestCommonPrefix(new String[]{"a", ""}));
    }

    static class StringArrayConverter extends SimpleArgumentConverter {
        @Override
        protected String[] convert(Object source, Class<?> targetType) {
            String str = source != null ? source.toString() : "";
            if (str.isEmpty()) return new String[0];
            return Arrays.stream(str.split(",", -1)).toArray(String[]::new);
        }
    }
}
