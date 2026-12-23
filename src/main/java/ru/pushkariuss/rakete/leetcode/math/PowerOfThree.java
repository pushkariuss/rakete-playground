package ru.pushkariuss.rakete.leetcode.math;

/**
 * Given an integer n, return true if it is a power of three. Otherwise, return false.
 * An integer n is a power of three, if there exists an integer x such that n == 3x.
 * <p>
 * Example 1:
 * Input: n = 27
 * Output: true
 * Explanation: 27 = 3^3
 * <p>
 * Example 2:
 * Input: n = 0
 * Output: false
 * Explanation: There is no x where 3x = 0.
 * <p>
 * Example 3:
 * Input: n = -1
 * Output: false
 * Explanation: There is no x where 3x = (-1).
 * <p>
 * Constraints:
 * -231 <= n <= 231 - 1
 * <p>
 * Follow up: Could you solve it without loops/recursion?
 */
public class PowerOfThree {

    private static final double LOG_10_OF_3 = Math.log10(3);
    private static final double LN_OF_3 = Math.log(3);
    private static final int MAX_POWER_OF_THREE = (int) Math.pow(3, (int) (Math.log10(Integer.MAX_VALUE) / LOG_10_OF_3));
    private static final double EPSILON_PRECISION = 10e-10;

    public boolean isPowerOfThree(int n) {
//        return isPowerOfThreeIterative(n);
        return isPowerOfThreeRecursive(n);
    }

    boolean isPowerOfThreeIterative(int n) {
        if (n <= 0 || n % 2 == 0) return false;
        while (n > 1) {
            if (n % 3 != 0) {
                return false;
            }
            n = n / 3;
        }

        return true;
    }

    boolean isPowerOfThreeRecursive(int n) {
        if (n <= 0 || n % 2 == 0) return false;
        if (n > 1) return n % 3 == 0 && isPowerOfThreeRecursive(n / 3);
        return true;
    }

    /**
     * Use maximum power of three in the range of integers which is 3^19.
     * Can be used because maximum power of three is divisible by all powers of three.
     * Works only for primes (i.e. 2, 3, 5, 7, ...)
     *
     * @see #MAX_POWER_OF_THREE
     */
    boolean isPowerOfThreeOptimized(int n) {
        if (n <= 0) return false;
        return MAX_POWER_OF_THREE % n == 0;
    }

    /**
     * Use log10 because it's more accurate in the range of integers than natural logarithm ln
     *
     * @see java.lang.Math#log10
     * @see java.lang.Math#log
     */
    boolean isPowerOfThreeLog10(int n) {
        return n > 0 && (Math.log10(n) / LOG_10_OF_3) % 1 == 0;
    }

    /**
     * Use Math.log with the epsilon to avoid floating point precision issues
     *
     * @see java.lang.Math#log
     * @see #EPSILON_PRECISION which is always less than difference between lg(n) and lg(n-1) (for 0 < n <= Integer.MAX_VALUE)
     */
    boolean isPowerOfThreeLnWithEpsilon(int n) {
        if (n <= 0) return false;
        final double log3 = Math.log(n) / LN_OF_3;
        return Math.abs(log3 - Math.round(log3)) < EPSILON_PRECISION;
    }

    /**
     * Use Math.log with the round and power to avoid floating point precision issues
     *
     * @see java.lang.Math#log
     */
    boolean isPowerOfThreeLnWithPow(int n) {
        if (n <= 0) return false;
        final long pow = Math.round(Math.log(n) / LN_OF_3);
        return n == Math.pow(3, pow);
    }
}
