package ru.pushkariuss.rakete.leetcode.dynamicprogramming;

/**
 * You are a professional robber planning to rob houses along a street.
 * Each house has a certain amount of money stashed,
 * the only constraint stopping you from robbing each of them is that adjacent houses
 * have security systems connected and it will automatically contact the police
 * if two adjacent houses were broken into on the same night.
 * Given an integer array nums representing the amount of money of each house,
 * return the maximum amount of money you can rob tonight without alerting the police.
 * <p>
 * Example 1:
 * Input: nums = [1,2,3,1]
 * Output: 4
 * Explanation: Rob house 1 (money = 1) and then rob house 3 (money = 3).
 * Total amount you can rob = 1 + 3 = 4.
 * <p>
 * Example 2:
 * Input: nums = [2,7,9,3,1]
 * Output: 12
 * Explanation: Rob house 1 (money = 2), rob house 3 (money = 9) and rob house 5 (money = 1).
 * Total amount you can rob = 2 + 9 + 1 = 12.
 * <p>
 * Constraints:
 * 1 <= nums.length <= 100
 * 0 <= nums[i] <= 400
 */
public class HouseRobber {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0) throw new IllegalArgumentException("invalid input");
        if (nums.length == 1) {
            if (nums[0] < 0) throw new IllegalArgumentException("invalid input");
            return nums[0];
        }

        int sum1 = nums[0];
        int sum2 = nums[1];
        if (sum1 < 0 || sum2 < 0) throw new IllegalArgumentException("invalid input");
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] < 0) throw new IllegalArgumentException("invalid input");

            if (i % 2 == 0) {
                if (i - 2 > 0) {
                    sum1 = Math.max(sum2 - nums[i - 1] + nums[i], sum1 + nums[i]);
                } else {
                    sum1 += nums[i];
                }
            } else {
                sum2 = Math.max(sum1 - nums[i - 1] + nums[i], sum2 + nums[i]);
            }
        }
        return Math.max(sum1, sum2);
    }
}
