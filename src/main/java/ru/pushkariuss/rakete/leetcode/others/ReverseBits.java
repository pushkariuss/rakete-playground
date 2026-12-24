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

    public int reverseBits(int n) {
        int reversed = 0;
        for (int i = 0; i < 32; i++) {
            reversed <<= 1;
            reversed += (n >>> i) & 1;
        }
        return reversed;
    }
}
