package ru.pushkariuss.rakete.leetcode.others;

/**
 * Reverse bits of a given 32 bits signed integer.
 * <p>
 * Example 1:
 * Input: n = 43261596
 * Output: 964176192
 * Explanation:
 * Integer	    Binary
 * 43261596	    00000010100101000001111010011100
 * 964176192	00111001011110000010100101000000
 * <p>
 * Example 2:
 * Input: n = 2147483644
 * Output: 1073741822
 * Explanation:
 * Integer	    Binary
 * 2147483644	01111111111111111111111111111100
 * 1073741822	00111111111111111111111111111110
 * <p>
 * Constraints:
 * 0 <= n <= 231 - 2
 * n is even.
 * <p>
 * Follow up: If this function is called many times, how would you optimize it?
 */
public class ReverseBits {

    private static final int[] BYTES_REVERSE = precalculateReverse();

    public int reverseBits(int n) {
//        return reverseBitByBit(n);
        return reversePrecalculated(n);
    }

    int reverseBitByBit(int n) {
        int reversed = 0;
        for (int i = 0; i < 32; i++) {
            reversed = (reversed << 1) | (n >>> i) & 1;
        }
        return reversed;
    }

    int reversePrecalculated(int n) {
        return (BYTES_REVERSE[n & 0xFF] << 24) |
                (BYTES_REVERSE[(n >> 8) & 0xFF] << 16) |
                (BYTES_REVERSE[(n >> 16) & 0xFF] << 8) |
                BYTES_REVERSE[n >>> 24];
    }

    private static int[] precalculateReverse() {
        final int[] precalculated = new int[256];
        for (int i = 0; i < 256; i++) {
            int reversed = 0;
            for (int bit = 0; bit < 8; bit++) {
                reversed = (reversed << 1) | (i >>> bit) & 1;
            }
            precalculated[i] = reversed;
        }
        return precalculated;
    }
}
