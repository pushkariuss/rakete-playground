package ru.pushkariuss.rakete.leetcode;

/**
 * Given two strings needle and haystack, return the index of the first occurrence of needle in haystack,
 * or -1 if needle is not part of haystack.
 * <p>
 * Example 1:
 * <p>
 * Input: haystack = "sadbutsad", needle = "sad"
 * Output: 0
 * Explanation: "sad" occurs at index 0 and 6.
 * The first occurrence is at index 0, so we return 0.
 * Example 2:
 * <p>
 * Input: haystack = "leetcode", needle = "leeto"
 * Output: -1
 * Explanation: "leeto" did not occur in "leetcode", so we return -1.
 * <p>
 * <p>
 * Constraints:
 * <p>
 * 1 <= haystack.length, needle.length <= 104
 * haystack and needle consist of only lowercase English characters.
 */
public class ImplementStrStr {

    public int strStr(String haystack, String needle) {
        if (haystack == null || needle == null) {
            return -1;
        }

        final int len = haystack.length();
        final int nlen = needle.length();

        if (nlen == 0) return 0;
        if (nlen > len) return -1;

        int idx = 0;
        while (idx <= len - nlen) {
            int nidx = 0;
            while (nidx < nlen && haystack.charAt(idx + nidx) == needle.charAt(nidx)) {
                nidx++;
            }
            if (nidx == nlen) {
                return idx;
            }
            idx++;
        }

        return -1;
    }

    public static void main(String[] args) {
        ImplementStrStr strStr = new ImplementStrStr();
        System.out.println(strStr.strStr("mississippi", "issip"));
    }
}
