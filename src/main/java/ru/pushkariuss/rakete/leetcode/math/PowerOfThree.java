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

    boolean isPowerOfThreeOptimized(int n) {
        if (n <= 0 || n % 2 == 0) return false;
        throw new UnsupportedOperationException("not implemented");
    }
}
