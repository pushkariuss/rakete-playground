package ru.pushkariuss.rakete.leetcode.strings;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ImplementStrStrTest {

    private ImplementStrStr solution;

    @BeforeEach
    void setUp() {
        solution = new ImplementStrStr();
    }

    @ParameterizedTest(name = "haystack=\"{0}\", needle=\"{1}\" -> expected {2}")
    @CsvSource({
            "sadbutsad, sad, 0",
            "leetcode, leeto, -1",

            "hello, ll, 2",
            "abcdefg, efg, 4",

            "mississippi, issip, 4",
            "mississippi, pi, 9",
            "aaaaab, aaab, 2",

            "a, a, 0",
            "a, b, -1",

            "abc, abcd, -1",

            "exactmatch, exactmatch, 0"
    })
    @DisplayName("Standard and corner cases")
    void testStrStrCases(String haystack, String needle, int expected) {
        assertEquals(expected, solution.strStr(haystack, needle));
    }

    @Test
    @DisplayName("Empty strings and null")
    void testNullAndEmptyStrings() {
        assertEquals(-1, solution.strStr(null, "abc"));
        assertEquals(-1, solution.strStr("abc", null));
        assertEquals(-1, solution.strStr(null, null));
        assertEquals(0, solution.strStr("abc", ""));
        assertEquals(0, solution.strStr("", ""));
        assertEquals(-1, solution.strStr("", "a"));
    }
}
