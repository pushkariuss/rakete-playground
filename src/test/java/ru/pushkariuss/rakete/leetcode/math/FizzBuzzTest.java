package ru.pushkariuss.rakete.leetcode.math;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTest {

    private FizzBuzz solution;

    @BeforeEach
    void setUp() {
        solution = new FizzBuzz();
    }

    @ParameterizedTest(name = "n = {0} -> expected {1}")
    @CsvSource({
            "3, '1,2,Fizz'",
            "5, '1,2,Fizz,4,Buzz'",
            "15, '1,2,Fizz,4,Buzz,Fizz,7,8,Fizz,Buzz,11,Fizz,13,14,FizzBuzz'",
    })
    @DisplayName("Standard cases")
    void standardCases(int n, String expected) {
        assertEquals(expected, String.join(",", solution.fizzBuzz(n)));
    }
}