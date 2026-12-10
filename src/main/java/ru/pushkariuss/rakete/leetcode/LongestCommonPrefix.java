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
        if (strs == null || strs.length == 0) return "";
        for (String str : strs) if (str == null) return "";

        Arrays.sort(strs);

        String lcp = strs[0];
        for (int i = 0; i < strs.length - 1; i++) {
            final String cp = commonPrefix(strs[i], strs[i + 1]);
            if (cp.isEmpty()) {
                return "";
            }
            if (lcp.length() > cp.length()) {
                lcp = cp;
            }
        }
        return lcp;
    }

    private String commonPrefix(String str1, String str2) {
        if (str1.isEmpty() || str2.isEmpty()) {
            return "";
        }

        final int len = Math.min(str1.length(), str2.length());
        int x = 0;
        while (x < len && str1.charAt(x) == str2.charAt(x)) {
            x++;
        }
        return str1.substring(0, x);
    }

    public static void main(String[] args) {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        System.out.println(lcp.longestCommonPrefix(new String[]{"ca1", "ca2", "dog", "doracecar", "cr",}));
    }
}
