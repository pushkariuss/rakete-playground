package ru.pushkariuss.rakete.leetcode.others;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class PascalsTriangleTest {

    private static final int MAX_PASCALS_TRIANGLE_HEIGHT = 30;
    private PascalsTriangle solution;

    @BeforeEach
    void setUp() {
        solution = new PascalsTriangle();
    }

    @ParameterizedTest(name = "n = {0}")
    @MethodSource("numRows")
    @DisplayName("Standard cases")
    void standardCases(int n) {
        test(n);
    }

    @ParameterizedTest(name = "n = {0}")
    @ValueSource(ints = {100, 50, 31, 0, -1, -10, Integer.MIN_VALUE})
    @DisplayName("Incorrect input cases")
    void incorrectInputCases(int n) {
        testInvalid(n);
    }

    private void test(int n) {
        checkPascalsTriangle(n, solution.generate(n));
    }

    private void testInvalid(int n) {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class, () -> solution.generate(n));
        assertEquals("numRows must be greater than 0 and less than or equals to 30", ex1.getMessage());
    }

    private void checkPascalsTriangle(int n, List<List<Integer>> pascalsTriangle) {
        assertEquals(n, pascalsTriangle.size(), "Incorrect Pascal's triangle's height");
        assertEquals(List.of(1), pascalsTriangle.getFirst());
        if (n > 1) {
            List<Integer> prev = List.of(1, 1);
            assertEquals(prev, pascalsTriangle.get(1));
            for (int i = 2; i < n; i++) {
                final List<Integer> row = pascalsTriangle.get(i);
                assertEquals(i + 1, row.size());
                assertEquals(1, row.getFirst());
                for (int j = 1; j < i; j++) {
                    Integer actual = row.get(j);
                    assertTrue(actual != null && actual > 0);
                    assertEquals(prev.get(j - 1) + prev.get(j), actual);
                }
                assertEquals(1, row.getLast());
                prev = row;
            }
            assertEquals(n, pascalsTriangle.getLast().size());
        }
    }

    private static IntStream numRows() {
        return IntStream.rangeClosed(1, MAX_PASCALS_TRIANGLE_HEIGHT);
    }
}