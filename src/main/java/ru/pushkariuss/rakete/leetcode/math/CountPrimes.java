package ru.pushkariuss.rakete.leetcode.math;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
        final boolean[] primes = new boolean[n / 2 - 1];
        Arrays.fill(primes, true);

        for (int i = 0; i < primes.length; i++) {
            if (!primes[i]) continue;

            final int p = i * 2 + 3;
            if (p > limit) {
                break;
            }
            int pow = p * p;
            while (pow < n) {
                primes[pow / 2 - 1] = false;
                pow += 2 * p;
            }
        }

        int count = 1; // 2 is prime
        for (boolean p : primes) if (p) count++;
        return count;
    }
}
