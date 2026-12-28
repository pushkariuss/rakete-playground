package ru.pushkariuss.rakete.leetcode.arrays;

/**
 * Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.
 * <p>
 * Example 1:
 * Input: nums = [1,2,3,4,5,6,7], k = 3
 * Output: [5,6,7,1,2,3,4]
 * <p>
 * Example 2:
 * Input: nums = [-1,-100,3,99], k = 2
 * Output: [3,99,-1,-100]
 * <p>
 * Constraints:
 * 1 <= nums.length <= 105
 * -231 <= nums[i] <= 231 - 1
 * 0 <= k <= 105
 * <p>
 * Follow up:
 * <p>
 * Try to come up with as many solutions as you can.
 * There are at least three different ways to solve this problem.
 * Could you do it in-place with O(1) extra space?
 */
public class RotateArray {
    public void rotate(int[] nums, int k) {
//        rotateWithTheSecondArray(nums, k);
        rotateInPlaceWithSwaps(nums, k);
    }

    void rotateWithTheSecondArray(int[] nums, int k) {
        if (nums == null || nums.length == 0) return;
        k %= nums.length;
        if (k == 0) return;

        final int[] tmp = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            tmp[i] = nums[i];
        }
        for (int i = 0; i < k; i++) {
            nums[i] = tmp[tmp.length - k + i];
        }
        for (int i = k; i < nums.length; i++) {
            nums[i] = tmp[i - k];
        }
    }

    void rotateInPlaceWithSwaps(int[] nums, int k) {
        if (nums == null || nums.length == 0) return;
        k %= nums.length;
        if (k == 0) return;

        for (int i = 0, n = 0; i < nums.length && n < nums.length; i++) {
            int prev = nums[i];
            int idx = i;
            do {
                idx = (idx + k) % nums.length;
                int tmp = nums[idx];
                nums[idx] = prev;
                prev = tmp;
                n++;
                if (idx == i) break;
            } while (n < nums.length);
        }
    }

    void rotateInPlaceWithReversions(int[] nums, int k) {
        if (nums == null || nums.length == 0) return;
        k %= nums.length;
        if (k == 0) return;

        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    private void reverse(int[]nums, int left, int right) {
        while (left < right) {
            int tmp = nums[left];
            nums[left++] = nums[right];
            nums[right--] = tmp;
        }
    }
}
