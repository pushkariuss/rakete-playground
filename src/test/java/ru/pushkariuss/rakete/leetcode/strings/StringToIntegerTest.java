package ru.pushkariuss.rakete.leetcode.strings;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StringToIntegerTest {

    private final StringToInteger solution = new StringToInteger();

    @ParameterizedTest(name = "input=\"{0}\" -> expected {1}")
    @MethodSource("atoiCases")
    void testMyAtoi(String input, int expected) {
        assertEquals(expected, solution.myAtoi(input));
    }

    static Stream<Arguments> atoiCases() {
        return Stream.of(
                Arguments.of(null, 0),
                Arguments.of("", 0),
                Arguments.of("   ", 0),
                Arguments.of("42", 42),
                Arguments.of("   -42", -42),
                Arguments.of(" +42", 42),
                Arguments.of("0009988990", 9988990),
                Arguments.of("-0000123", -123),
                Arguments.of("0000", 0),
                Arguments.of("-0", 0),
                Arguments.of("4193 with words", 4193),
                Arguments.of("words and 987", 0),
                Arguments.of("3.14159", 3),
                Arguments.of("12 34", 12),
                Arguments.of("+", 0),
                Arguments.of("-", 0),
                Arguments.of("+-12", 0),
                Arguments.of("-+12", 0),
                Arguments.of("  - 42", 0),
                Arguments.of("2147483647", Integer.MAX_VALUE),
                Arguments.of("2147483648", Integer.MAX_VALUE),
                Arguments.of("-2147483648", Integer.MIN_VALUE),
                Arguments.of("-2147483649", Integer.MIN_VALUE),
                Arguments.of("91283472332", Integer.MAX_VALUE),
                Arguments.of("-91283472332", Integer.MIN_VALUE),
                Arguments.of("0".repeat(190) + "2147483647", Integer.MAX_VALUE),
                Arguments.of("9".repeat(200), Integer.MAX_VALUE),
                Arguments.of("-" + "9".repeat(199), Integer.MIN_VALUE)
        );
    }
}