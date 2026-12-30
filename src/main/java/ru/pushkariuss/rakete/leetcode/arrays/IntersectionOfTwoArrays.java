package ru.pushkariuss.rakete.leetcode.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Given two integer arrays nums1 and nums2, return an array of their intersection.
 * Each element in the result must appear as many times as it shows in both arrays
 * and you may return the result in any order.
 * <p>
 * Example 1:
 * Input: nums1 = [1,2,2,1], nums2 = [2,2]
 * Output: [2,2]
 * <p>
 * Example 2:
 * Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
 * Output: [4,9]
 * Explanation: [9,4] is also accepted.
 * <p>
 * Constraints:
 * 1 <= nums1.length, nums2.length <= 1000
 * 0 <= nums1[i], nums2[i] <= 1000
 * <p>
 * Follow up:
 * What if the given array is already sorted? How would you optimize your algorithm?
 * What if nums1's size is small compared to nums2's size? Which algorithm is better?
 * What if elements of nums2 are stored on disk,
 * and the memory is limited such that you cannot load all elements into the memory at once?
 */
public class IntersectionOfTwoArrays {

    public int[] intersect(int[] nums1, int[] nums2) {
        return intersectWithMap(nums1, nums2);
    }

    int[] intersectWithMap(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null || nums1.length == 0 || nums2.length == 0) return new int[0];
        if (nums1.length < nums2.length) {
            return doIntersectWithMap(nums1, nums2);
        } else {
            return doIntersectWithMap(nums1, nums2);
        }
    }

    private int[] doIntersectWithMap(int[] nums1, int[] nums2) {
        final int minLength = Math.min(nums1.length, nums2.length);
        final int[] result = new int[minLength];
        final Map<Integer, Integer> map = new HashMap<>(minLength);
        for (int num : nums1) {
            map.compute(num, (k, v) -> v == null ? 1 : v + 1);
        }
        int pos = 0;
        for (int num : nums2) {
            Integer count;
            if ((count = map.get(num)) != null && count > 0) {
                result[pos++] = num;
                map.put(num, count - 1);
            }
        }
        return Arrays.copyOf(result, pos);
    }

    int[] intersectWithSort(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null || nums1.length == 0 || nums2.length == 0) return new int[0];
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        if (nums1[0] > nums2[nums2.length - 1] || nums1[nums1.length - 1] < nums2[0]) {
            return new int[0];
        } else {
            if (nums1.length < nums2.length) {
                return findIntersection(nums1, nums2);
            } else {
                return findIntersection(nums2, nums1);
            }
        }
    }

    private static int[] findIntersection(int[] nums1, int[] nums2) {
        final int[] result = new int[Math.min(nums1.length, nums2.length)];
        int i = 0, j = 0, pos = 0;
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) {
                i++;
            } else if (nums1[i] > nums2[j]) {
                j++;
            } else {
                result[pos++] = nums1[i++];
                j++;
            }
        }
        return Arrays.copyOf(result, pos);
    }
}
