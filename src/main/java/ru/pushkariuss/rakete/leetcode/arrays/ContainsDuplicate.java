package ru.pushkariuss.rakete.leetcode.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Given an integer array nums, return true if any value appears at least twice in the array,
 * and return false if every element is distinct.
 * <p>
 * Example 1:
 * Input: nums = [1,2,3,1]
 * Output: true
 * <p>
 * Example 2:
 * Input: nums = [1,2,3,4]
 * Output: false
 * <p>
 * Example 3:
 * Input: nums = [1,1,1,3,3,4,3,2,4,2]
 * Output: true
 * <p>
 * Constraints:
 * <p>
 * 1 <= nums.length <= 105
 * -109 <= nums[i] <= 109
 */
public class ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
//        return containsDuplicateLogarithmicWithSorting(nums);
//        return containsDuplicateLinearWithAdditionalMemory(nums);
        return containsDuplicateLinearWithAdditionalMemory(nums);
    }

    boolean containsDuplicateLogarithmicWithSorting(int[] nums) {
        if (nums == null) return false;
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }
        return false;
    }

    boolean containsDuplicateLinearWithAdditionalMemory(int[] nums) {
        if (nums == null) return false;
        final Set<Integer> set = HashSet.newHashSet(nums.length);
        for (int num : nums) {
            if (!set.add(num)) return true;
        }
        return false;
    }

    boolean containsDuplicateQuadratic(int[] nums) {
        if (nums == null) return false;
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) return true;
            }
        }
        return false;
    }
}
