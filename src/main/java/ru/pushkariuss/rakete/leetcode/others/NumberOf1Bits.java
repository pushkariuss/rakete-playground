package ru.pushkariuss.rakete.leetcode.others;

/**
 * Given a positive integer n, write a function that returns the number of set bits in its binary representation
 * (also known as the Hamming weight).
 * <p>
 * Example 1:
 * Input: n = 11
 * Output: 3
 * Explanation: The input binary string 1011 has a total of three set bits.
 * <p>
 * Example 2:
 * Input: n = 128
 * Output: 1
 * Explanation: The input binary string 10000000 has a total of one set bit.
 * <p>
 * Example 3:
 * Input: n = 2147483645
 * Output: 30
 * Explanation: The input binary string 1111111111111111111111111111101 has a total of thirty set bits.
 * <p>
 * Constraints: 1 <= n <= 231 - 1
 * <p>
 * Follow up: If this function is called many times, how would you optimize it?
 */
public class NumberOf1Bits {
    public int hammingWeight(int n) {
//        return hammingWeightShifts(n);
        return hammingWeightShiftsByteOptimized(n);
    }

    int hammingWeightShifts(int n) {
        return countShifts(n, 32);
    }

    int hammingWeightShiftsByteOptimized(int n) {
        if (n == 0) return 0;
        if (n == Integer.MAX_VALUE) return 31;
        if (n == Integer.MIN_VALUE) return 1;
        if (n == -1) return 32;

        if (n > 0) {
            if (n < 256) { // 00000000 00000000 00000000 11111111
                return countShifts(n, 8);
            } else if (n < 65536) { // 00000000 00000000 11111111 11111111
                return countShifts(n, 16);
            } else if (n < 16777216) { // 00000000 11111111 11111111 11111111
                return countShifts(n, 24);
            } else { // 01111111 11111111 11111111 11111111
                return countShifts(n, 31);
            }
        } else {
            if (n > -256) { // 11111111 11111111 11111111 00000000
                return 24 + countShifts(n, 8);
            } else if (n > -65536) { // 11111111 11111111 00000000 00000000
                return 16 + countShifts(n, 16);
            } else if (n > -16777216) { // 11111111 00000000 00000000 00000000
                return 8 + countShifts(n, 24);
            } else { // 10000000 00000000 00000000 00000000
                return 1 + countShifts(n, 31);
            }
        }
    }

    private static int countShifts(int n, int bits) {
        int count = 0;
        for (int i = 0; i < bits; i++) {
            count += (n >> i) & 1;
        }
        return count;
    }

}
