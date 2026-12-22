package ru.pushkariuss.rakete.leetcode.design;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinStackTest {
    private MinStack solution;

    @BeforeEach
    void setUp() {
        solution = new MinStack();
    }

    @Test
    void standardCases() {
        solution.push(-2);
        solution.push(0);
        solution.push(-3);
        assertEquals(-3, solution.getMin());
        solution.pop();
        assertEquals(0, solution.top());
        assertEquals(-2, solution.getMin());
    }

    @Test
    void duplicateMinimums() {
        solution.push(5);
        solution.push(2);
        solution.push(2);
        solution.push(3);

        assertEquals(2, solution.getMin());
        solution.pop(); // убрали 3
        assertEquals(2, solution.getMin());
        solution.pop(); // убрали второй 2
        assertEquals(2, solution.getMin());
        solution.pop(); // убрали первый 2
        assertEquals(5, solution.getMin());
    }

    @Test
    void extremeIntBoundaries() {
        solution.push(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, solution.getMin());
        assertEquals(Integer.MAX_VALUE, solution.top());

        solution.push(Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, solution.getMin());
        assertEquals(Integer.MIN_VALUE, solution.top());

        solution.pop();
        assertEquals(Integer.MAX_VALUE, solution.getMin());
    }

    @Test
    void pushAfterEmptying() {
        solution.push(10);
        solution.push(5);
        solution.pop();
        solution.pop();

        solution.push(20);
        assertEquals(20, solution.top());
        assertEquals(20, solution.getMin());
    }

}