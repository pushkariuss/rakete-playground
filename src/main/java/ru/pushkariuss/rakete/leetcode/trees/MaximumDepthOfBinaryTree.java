package ru.pushkariuss.rakete.leetcode.trees;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Given the root of a binary tree, return its maximum depth.
 * A binary tree's maximum depth is the number of nodes along the longest path from the root
 * node down to the farthest leaf node.
 * <p>
 * Example 1:
 * Input: root = [3,9,20,null,null,15,7]
 * Output: 3
 * <p>
 * Example 2:
 * Input: root = [1,null,2]
 * Output: 2
 * <p>
 * Constraints:
 * The number of nodes in the tree is in the range [0, 104].
 * -100 <= Node.val <= 100
 */
public class MaximumDepthOfBinaryTree {
    public int maxDepth(TreeNode root) {
//        return maxDepthDepthFirstSearch(root);
        return maxDepthBreadthFirstSearch(root);
    }

    private int maxDepthDepthFirstSearch(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    private int maxDepthBreadthFirstSearch(TreeNode root) {
        if (root == null) return 0;

        final Queue<TreeNode> queue = new ArrayDeque<>();
        int depth = 0;
        queue.offer(root);
        while (!queue.isEmpty()) {
            final int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                final TreeNode node = queue.poll();
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            depth++;
        }

        return depth;
    }

}
