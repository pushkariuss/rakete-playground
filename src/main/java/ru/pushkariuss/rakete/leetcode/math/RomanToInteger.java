package ru.pushkariuss.rakete.leetcode.math;

import java.util.Map;

/**
 * Roman numerals are represented by seven different symbols: I, V, X, L, C, D and M.
 * <p>
 * Symbol       Value
 * I             1
 * V             5
 * X             10
 * L             50
 * C             100
 * D             500
 * M             1000
 * For example, 2 is written as II in Roman numeral, just two ones added together.
 * 12 is written as XII, which is simply X + II.
 * The number 27 is written as XXVII, which is XX + V + II.
 * <p>
 * Roman numerals are usually written largest to smallest from left to right.
 * However, the numeral for four is not IIII.
 * Instead, the number four is written as IV.
 * Because the one is before the five we subtract it making four.
 * The same principle applies to the number nine, which is written as IX.
 * There are six instances where subtraction is used:
 * I can be placed before V (5) and X (10) to make 4 and 9.
 * X can be placed before L (50) and C (100) to make 40 and 90.
 * C can be placed before D (500) and M (1000) to make 400 and 900.
 * Given a roman numeral, convert it to an integer.
 * <p>
 * Example 1:
 * Input: s = "III"
 * Output: 3
 * Explanation: III = 3.
 * <p>
 * Example 2:
 * Input: s = "LVIII"
 * Output: 58
 * Explanation: L = 50, V= 5, III = 3.
 * <p>
 * Example 3:
 * Input: s = "MCMXCIV"
 * Output: 1994
 * Explanation: M = 1000, CM = 900, XC = 90 and IV = 4.
 * <p>
 * Constraints:
 * 1 <= s.length <= 15
 * s contains only the characters ('I', 'V', 'X', 'L', 'C', 'D', 'M').
 * It is guaranteed that s is a valid roman numeral in the range [1, 3999].
 */
public class RomanToInteger {

    private final static Map<Character, Integer> ROMANS = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000
    );

    public int romanToInt(String s) {
        validateInput(s);

        int result = 0;
        int prev = 0;
        for (int i = 0; i < s.length(); i++) {
            final Integer cur = ROMANS.get(s.charAt(i));
            if (cur == null) throwInvalidInput(s);

            if (prev > 0 && prev < cur) {
                if ((prev == 1 || prev == 10 || prev == 100) && (cur / prev == 5 || cur / prev == 10)) {
                    result += cur - prev - prev;
                } else {
                    throwInvalidInput(s);
                }
            } else {
                if (prev == cur) {
                    checkRepeatedLetters(s, prev, i, cur);
                }
                result += cur;
            }

            prev = cur;
        }
        return result;
    }

    private static void checkRepeatedLetters(String s, int prev, int i, Integer cur) {
        if ((prev != 1 && prev != 10 && prev != 100 && prev != 1000) ||
                (i - 3 >= 0 && ROMANS.get(s.charAt(i - 2)).intValue() == cur &&
                        ROMANS.get(s.charAt(i - 3)).intValue() == cur)) {
            throwInvalidInput(s);
        }
    }

    private static void validateInput(String s) {
        if (s == null || s.isEmpty()) {
            throwInvalidInput(s);
        }
        for (int i = 0; i < s.length(); i++) {
            if (!ROMANS.containsKey(s.charAt(0))) {
                throwInvalidInput(s);
            }
        }
    }

    private static void throwInvalidInput(String s) {
        throw new IllegalArgumentException("invalid input: " + s);
    }
}
