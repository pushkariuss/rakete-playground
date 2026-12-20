package ru.pushkariuss.rakete.leetcode.dynamicprogramming;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class BestTimeToBuyAndSellStockTest {
    private BestTimeToBuyAndSellStock solution;

    @BeforeEach
    void setUp() {
        solution = new BestTimeToBuyAndSellStock();
    }

    @ParameterizedTest(name = "prices = {0} -> expected max profit {1}")
    @CsvSource({
            "'7,1,5,3,6,4', 5",
            "'7,6,4,3,1', 0",
            "'2,1,2,1,0,1,2', 2",
    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] prices, int expected) {
        assertEquals(expected, solution.maxProfit(prices));
    }
}