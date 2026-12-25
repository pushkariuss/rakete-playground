package ru.pushkariuss.rakete.leetcode.arrays;

/**
 * You are given an integer array nums sorted in non-decreasing order.
 * Let k be the number of distinct elements in nums.
 * Your task is to:
 * Modify nums in-place so that its first k elements contain each distinct value exactly once, in sorted order.
 * Return k.
 * Only the first k elements of nums are checked. The remaining elements can have any value, and you do not need to change the length of the array.
 * <p>
 * Example 1:
 * Input: nums = [1,1,2]
 * Output: 2, nums = [1,2,_]
 * <p>
 * Example 2:
 * Input: nums = [0,0,1,1,1,2,2,3,3,4]
 * Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
 * <p>
 * Constraints:
 * 1 <= nums.length <= 3 * 104
 * -100 <= nums[i] <= 100
 * nums is sorted in non-decreasing order.
 */
public class RemoveDuplicatesFromSortedArray {

    public int removeDuplicates(int[] nums) {
        int k = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[k]) {
                nums[++k] = nums[i];
            }
        }
        return k + 1;
    }
}
