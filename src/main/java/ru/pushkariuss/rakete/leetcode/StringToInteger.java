package ru.pushkariuss.rakete.leetcode;

/**
 * Implement the myAtoi(string s) function, which converts a string to a 32-bit signed integer.
 * <p>
 * The algorithm for myAtoi(string s) is as follows:
 * <p>
 * Whitespace: Ignore any leading whitespace (" ").
 * Signedness: Determine the sign by checking if the next character is '-' or '+', assuming positivity if neither present.
 * Conversion: Read the integer by skipping leading zeros until a non-digit character is encountered or the end of
 * the string is reached. If no digits were read, then the result is 0.
 * Rounding: If the integer is out of the 32-bit signed integer range [-231, 231 - 1], then round the integer to
 * remain in the range. Specifically, integers less than -231 should be rounded to -231, and integers greater
 * than 231 - 1 should be rounded to 231 - 1.
 * <p>
 * Return the integer as the final result.
 * <p>
 * Constraints:
 * 0 <= s.length <= 200
 * s consists of English letters (lower-case and upper-case), digits (0 - 9), ' ', '+', '-', and '.'.
 */
public class StringToInteger {

    public int myAtoi(String s) {
        if (s != null && !s.isBlank()) {
            final char[] chars = s.toCharArray();

            int x = 0;
            while (chars[x] == ' ') {
                x++;
                if (x >= chars.length) return 0;
            }

            final int sign = chars[x] != '-' ? 1 : -1;
            if (chars[x] == '-' || chars[x] == '+') x++;

            while (x < chars.length && chars[x] == '0') {
                x++;
            }

            final int start = x;
            while (x < chars.length && chars[x] >= '0' && chars[x] <= '9') {
                if (x - start > 9) {
                    return sign > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                x++;
            }
            final int end = x - 1;

            int integer = 0;
            boolean mightOverflow = end - start == 9;
            for (int i = start; i <= end; i++) {
                final int pow = end - i;
                final int digit = (chars[i] - '0') * sign;
                final int dec = (int) Math.pow(10, pow);

                if (mightOverflow) {
                    final int max = sign > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                    final int maxDigit = (max / dec) % 10;
                    if (sign > 0 && maxDigit < digit || sign < 0 && maxDigit > digit) {
                        return max;
                    } else if (sign > 0 && maxDigit > digit || sign < 0 && maxDigit < digit) {
                        mightOverflow = false;
                    }
                }

                integer += digit * dec;
            }

            return integer;
        }
        return 0;
    }

    public static void main(String[] args) {
        StringToInteger stoi = new StringToInteger();
        System.out.println(stoi.myAtoi("0009988990"));
    }
}
