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
        if (s == null || s.isEmpty()) {
            return 0;
        }

        final int len = s.length();
        int x = 0;
        while (x < len && s.charAt(x) == ' ') {
            x++;
        }

        if (x == len) return 0;

        int sign = 1;
        if (s.charAt(x) == '-' || s.charAt(x) == '+') {
            sign = s.charAt(x) == '-' ? -1 : 1;
            x++;
        }

        while (x < len && s.charAt(x) == '0') {
            x++;
        }

        final int limit = Integer.MAX_VALUE / 10;
        int integer = 0;
        while (x < len && s.charAt(x) >= '0' && s.charAt(x) <= '9') {
            final int digit = s.charAt(x) - '0';
            if (integer > limit || (integer == limit && digit > 7)) {
                return sign > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            integer = integer * 10 + digit;
            x++;
        }

        return integer * sign;
    }

    public static void main(String[] args) {
        StringToInteger stoi = new StringToInteger();
        System.out.println(stoi.myAtoi("0009988990"));
    }
}
