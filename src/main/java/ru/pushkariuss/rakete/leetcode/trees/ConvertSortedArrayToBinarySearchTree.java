package ru.pushkariuss.rakete.leetcode.trees;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Given an integer array nums where the elements are sorted in ascending order,
 * convert it to a height-balanced binary search tree.
 * <p>
 * Example 1:
 * Input: nums = [-10,-3,0,5,9]
 * Output: [0,-3,9,-10,null,5]
 * Explanation: [0,-10,5,null,-3,null,9] is also accepted:
 * <p>
 * Example 2:
 * Input: nums = [1,3]
 * Output: [3,1]
 * Explanation: [1,null,3] and [3,1] are both height-balanced BSTs.
 * <p>
 * Constraints:
 * 1 <= nums.length <= 104
 * -104 <= nums[i] <= 104
 * nums is sorted in a strictly increasing order.
 */
public class ConvertSortedArrayToBinarySearchTree {
    public TreeNode sortedArrayToBST(int[] nums) {
        if (nums == null || nums.length == 0) return null;

//        return sortedArrayToBSTRecursive(nums, 0, nums.length - 1);
        return sortedArrayToBSTIterative(nums);
    }

    private TreeNode sortedArrayToBSTRecursive(int[] nums, int left, int right) {
        if (left > right) return null;

        final int mid = left + (right - left) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = sortedArrayToBSTRecursive(nums, left, mid - 1);
        root.right = sortedArrayToBSTRecursive(nums, mid + 1, right);

        return root;
    }

    private TreeNode sortedArrayToBSTIterative(int[] nums) {
        final Queue<ArrayEntry> queue = new ArrayDeque<>();
        int mid = (nums.length - 1) / 2;
        final TreeNode root = new TreeNode(nums[mid]);
        queue.offer(new ArrayEntry(root, 0, mid - 1, mid + 1, nums.length - 1));

        while (!queue.isEmpty()) {
            final ArrayEntry entry = queue.poll();
            if (entry.minLeft <= entry.maxLeft) {
                mid = entry.minLeft + (entry.maxLeft - entry.minLeft) / 2;
                entry.node.left = new TreeNode(nums[mid]);
                queue.offer(new ArrayEntry(entry.node.left, entry.minLeft, mid - 1, mid + 1, entry.maxLeft));
            }

            if (entry.minRight <= entry.maxRight) {
                mid = entry.minRight + (entry.maxRight - entry.minRight) / 2;
                entry.node.right = new TreeNode(nums[mid]);
                queue.offer(new ArrayEntry(entry.node.right, entry.minRight, mid - 1, mid + 1, entry.maxRight));
            }
        }

        return root;
    }

    private record ArrayEntry(TreeNode node, int minLeft, int maxLeft, int minRight, int maxRight) {
    }
}
