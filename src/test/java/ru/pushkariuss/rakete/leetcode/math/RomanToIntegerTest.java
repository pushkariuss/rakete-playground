package ru.pushkariuss.rakete.leetcode.math;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class RomanToIntegerTest {
    private RomanToInteger solution;

    @BeforeEach
    void setUp() {
        solution = new RomanToInteger();
    }


    @ParameterizedTest(name = "roman = {0} -> expected {1}")
    @CsvSource({
            "III, 3",
            "LVIII, 58",
            "MCMXCIV, 1994",
    })
    @DisplayName("Standard cases")
    void standardCases(String roman, int expected) {
        assertEquals(expected, solution.romanToInt(roman));
    }

    @ParameterizedTest(name = "roman = {0}")
    @ValueSource(strings = {
            "LZ",
            "IIII",
            "VIIII",
            "XXXX",
            "CXXXX",
            "CCCC",
            "MCCCC",
            "MMMM",
            "VX",
            "VL",
            "LC",
            "LD",
            "DM",
            "VV",
            "LL",
            "DD",
    })
    @NullAndEmptySource
    @DisplayName("Invalid cases")
    void invalidCases(String roman) {
        assertThrows(
                IllegalArgumentException.class,
                () -> solution.romanToInt(roman),
                "invalid input: " + roman
        );
    }
}