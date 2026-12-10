package ru.pushkariuss.rakete.leetcode;


import java.util.Arrays;

/**
 * Write a function to find the longest common prefix string amongst an array of strings.
 * <p>
 * If there is no common prefix, return an empty string "".
 * <p>
 * Example 1:
 * <p>
 * Input: strs = ["flower","flow","flight"]
 * Output: "fl"
 * Example 2:
 * <p>
 * Input: strs = ["dog","racecar","car"]
 * Output: ""
 * Explanation: There is no common prefix among the input strings.
 * <p>
 * Constraints:
 * <p>
 * 1 <= strs.length <= 200
 * 0 <= strs[i].length <= 200
 * strs[i] consists of only lowercase English letters if it is non-empty.
 */
public class LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0 || strs[0] == null) return "";

        final String first = strs[0];
        final int firstLen = first.length();
        for (int i = 0; i < firstLen; i++) {
            final char ch = first.charAt(i);
            for (int j = 1; j < strs.length; j++) {
                final String cur = strs[j];
                if (cur == null) return "";
                final int curLen = cur.length();
                if (curLen == i || ch != cur.charAt(i)) {
                    return cur.substring(0, i);
                }
            }
        }

        return first;
    }

    public static void main(String[] args) {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        System.out.println(lcp.longestCommonPrefix(new String[]{"ca1", "ca2", "dog", "doracecar", "cr",}));
    }
}
