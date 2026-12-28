package ru.pushkariuss.rakete.leetcode.arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
 * You must implement a solution with a linear runtime complexity and use only constant extra space.
 * <p>
 * Example 1:
 * Input: nums = [2,2,1]
 * Output: 1
 * <p>
 * Example 2:
 * Input: nums = [4,1,2,1,2]
 * Output: 4
 * <p>
 * Example 3:
 * Input: nums = [1]
 * Output: 1
 * <p>
 * Constraints:
 * 1 <= nums.length <= 3 * 104
 * -3 * 104 <= nums[i] <= 3 * 104
 * <p>
 * Each element in the array appears twice except for one element which appears only once.
 */
public class SingleNumber {
    public int singleNumber(int[] nums) {
        return singleNumberXor(nums);
    }

    int singleNumberWithAdditionalMemory(int[] nums) {
        if (nums == null || nums.length == 0) throw new IllegalArgumentException("invalid input");
        final Set<Integer> set = HashSet.newHashSet(nums.length);
        for (int num : nums) {
            if (!set.add(num)) {
                set.remove(num);
            }
        }
        return set.iterator().next();
    }

    int singleNumberXor(int[] nums) {
        if (nums == null || nums.length == 0) throw new IllegalArgumentException("invalid input");
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }
        return xor;
    }
}
