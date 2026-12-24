package ru.pushkariuss.rakete.leetcode.dynamicprogramming;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.*;

class ClimbingStairsTest {

    private ClimbingStairs solution;

    @BeforeEach
    void setUp() {
        solution = new ClimbingStairs();
    }

    @ParameterizedTest(name = "n = {0} -> expected {1}")
    @CsvSource({
            "1, 1", "2, 2", "3, 3", "4, 5", "5, 8", "6, 13", "7, 21", "8, 34", "9, 55", "10, 89", "11, 144", "12, 233",
            "13, 377", "14, 610", "15, 987", "16, 1597", "17, 2584", "18, 4181", "19, 6765", "20, 10946", "21, 17711",
            "22, 28657", "23, 46368", "24, 75025", "25, 121393", "26, 196418", "27, 317811", "28, 514229", "29, 832040",
            "30, 1346269", "31, 2178309", "32, 3524578", "33, 5702887", "34, 9227465", "35, 14930352", "36, 24157817",
            "37, 39088169", "38, 63245986", "39, 102334155", "40, 165580141", "41, 267914296", "42, 433494437",
            "43, 701408733", "44, 1134903170", "45, 1836311903",
    })
    @DisplayName("Standard cases in range [1, 45]")
    void standardCases(int n, int expected) {
        checkStandardCases(n, expected, solution::climbStairs);
        checkStandardCases(n, expected, solution::climbStairsCombinatorial);
        checkStandardCases(n, expected, solution::climbStairsIterativeBottomUpDP);
        checkStandardCases(n, expected, solution::climbStairsRecursiveTopDownDP);
    }

    @ParameterizedTest(name = "n = {0} -> expected exception")
    @ValueSource(ints = {-1, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 46})
    @DisplayName("Invalid input cases")
    void invalidInputCases(int n) {
        checkInvalidInputCases(n, solution::climbStairs);
        checkInvalidInputCases(n, solution::climbStairsCombinatorial);
        checkInvalidInputCases(n, solution::climbStairsIterativeBottomUpDP);
        checkInvalidInputCases(n, solution::climbStairsRecursiveTopDownDP);
    }

    private void checkStandardCases(int n, int expected, Function<Integer, Integer> method) {
        assertEquals(expected, method.apply(n));
    }

    private void checkInvalidInputCases(int n, Function<Integer, Integer> method) {
        var ex = assertThrows(
                IllegalArgumentException.class,
                () -> method.apply(n)
        );
        assertEquals("stairs count \"n\" should be between 1 and 45 (inclusive)", ex.getMessage());
    }

}