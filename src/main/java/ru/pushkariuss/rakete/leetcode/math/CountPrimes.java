package ru.pushkariuss.rakete.leetcode.math;

import java.util.Arrays;

/**
 * Given an integer n, return the number of prime numbers that are strictly less than n.
 * <p>
 * Example 1:
 * Input: n = 10
 * Output: 4
 * Explanation: There are 4 prime numbers less than 10, they are 2, 3, 5, 7.
 * <p>
 * Example 2:
 * Input: n = 0
 * Output: 0
 * <p>
 * Example 3:
 * Input: n = 1
 * Output: 0
 * <p>
 * Constraints:
 * 0 <= n <= 5 * 106
 */
public class CountPrimes {
    public int countPrimes(int n) {
        if (n <= 2) return 0;

        // no need to calculate (prime^2) past this value
        final int limit = (int) Math.round(Math.sqrt(n));
        // no need to count even numbers
        final int size = n / 2 - 1;
        final boolean[] composites = new boolean[size];

        int count = 1; // 2 is prime
        for (int i = 0; i < size; i++) {
            if (!composites[i]) {
                count++;
                long p = i * 2L + 3;
                if (p <= limit) {
                    for (long multiple = p * p; multiple < n; multiple += 2 * p) {
                        composites[(int) multiple / 2 - 1] = true;
                    }
                }
            }
        }
        return count;
    }
}
