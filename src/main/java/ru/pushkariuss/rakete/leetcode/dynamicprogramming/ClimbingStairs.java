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
//        return climbStairsCombinatorial(n);
//        return climbStairsIterativeBottomUpDP(n);
        return climbStairsRecursiveTopDownDP(n);
    }

    int climbStairsIterativeBottomUpDP(int n) {
        assertBoundaries(n);

        if (n <= 2) return n;

        int prev2 = 1;
        int prev1 = 2;

        for (int i = 3; i <= n; i++) {
            final int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    int climbStairsRecursiveTopDownDP(int n) {
        assertBoundaries(n);
        if (n <= 2) return n;
        int[] memo = new int[n + 1];
        return climbStairsRecursiveTopDownDP(n, memo);
    }

    private static int climbStairsRecursiveTopDownDP(int n, int[] memo) {
        if (n <= 2) return n;
        if (memo[n] != 0) return memo[n];
        memo[n] = climbStairsRecursiveTopDownDP(n - 1, memo) +
                climbStairsRecursiveTopDownDP(n - 2, memo);
        return memo[n];
    }

    int climbStairsCombinatorial(int n) {
        assertBoundaries(n);
        long combinations = 1; // all the 1s

        for (int k = 1; k <= n / 2; k++) {
            // combinations of k 2s on the field of (n - k) positions
            combinations += combinations(n - k, k);
        }

        return (int) combinations;
    }

    private static long combinations(int n, int k) {
        k = Math.min(k, n - k);
        long result = 1;
        for (int i = 1; i <= k; i++) {
            result = Math.multiplyExact(result, n - k + i);
            result /= i;
        }
        return result;
    }

    private static void assertBoundaries(int n) {
        if (n < 1 || n > 45)
            throw new IllegalArgumentException("stairs count \"n\" should be between 1 and 45 (inclusive)");
    }

}
