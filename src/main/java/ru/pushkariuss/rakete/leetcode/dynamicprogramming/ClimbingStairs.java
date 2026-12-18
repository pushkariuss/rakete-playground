package ru.pushkariuss.rakete.leetcode.dynamicprogramming;

/**
 * You are climbing a staircase. It takes n steps to reach the top.
 * Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?
 * <p>
 * Example 1:
 * Input: n = 2
 * Output: 2
 * Explanation: There are two ways to climb to the top.
 * 1. 1 step + 1 step
 * 2. 2 steps
 * <p>
 * Example 2:
 * Input: n = 3
 * Output: 3
 * Explanation: There are three ways to climb to the top.
 * 1. 1 step + 1 step + 1 step
 * 2. 1 step + 2 steps
 * 3. 2 steps + 1 step
 * <p>
 * Constraints: 1 <= n <= 45
 */
public class ClimbingStairs {

    public int climbStairs(int n) {
        if (n < 1 || n > 45)
            throw new IllegalArgumentException("stairs count \"n\" should be between 1 and 45 (inclusive)");

        long combinations = 1; // all the 1s

        for (int k = 1; k <= n / 2; k++) {
            // combinations of k 2s on the field of (n - k) positions
            combinations += combinations(n - k, k);
        }

        return (int) combinations;
    }

    private long combinations(int n, int k) {
        k = Math.min(k, n - k);
        long result = 1;
        for (int i = 1; i <= k; i++) {
            result = Math.multiplyExact(result, n - k + i);
            result /= i;
        }
        return result;
    }

}
