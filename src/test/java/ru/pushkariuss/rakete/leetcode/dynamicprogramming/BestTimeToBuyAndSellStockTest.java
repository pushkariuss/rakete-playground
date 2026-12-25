package ru.pushkariuss.rakete.leetcode.dynamicprogramming;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;
import ru.pushkariuss.rakete.leetcode.IntArrayConverter;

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
            "'5,5,5,5', 0",
            "'9,1,2,3', 2",
            "'2,8,1', 6",
            "'0,10000', 10000",
    })
    @DisplayName("Standard cases")
    void standardCases(@ConvertWith(IntArrayConverter.class) int[] prices, int expected) {
        test(expected, prices);
    }

    @Test
    @DisplayName("Edge cases")
    void edgeCases() {
        test(0, null);
        test(0, new int[0]);
        test(0, new int[]{1});
        int[] prices = new int[100000];
        prices[99999] = 1;
        test(1, prices);
        test(0, new int[100001]);
    }

    private void test(int expected, int[] prices) {
        assertEquals(expected, solution.maxProfit(prices));
        assertEquals(expected, solution.maxProfitIterativeDP(prices));
        assertEquals(expected, solution.maxProfitIterativeQuadratic(prices));
    }
}