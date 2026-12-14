package ru.pushkariuss.rakete.leetcode.trees;

import java.util.*;

/**
 * Given the root of a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).
 * <p>
 * Example 1:
 * Input: root = [1,2,2,3,4,4,3]
 * Output: true
 * <p>
 * Example 2:
 * Input: root = [1,2,2,null,3,null,3]
 * Output: false
 * <p>
 * Constraints:
 * The number of nodes in the tree is in the range [1, 1000].
 * -100 <= Node.val <= 100
 * <p>
 * Follow up: Could you solve it both recursively and iteratively?
 */
public class SymmetricTree {
    public boolean isSymmetric(TreeNode root) {
//        return isSymmetricIterativeWithDeque(root);
//        return isSymmetricRecursive(root);
        return isSymmetricIterativeWithQueue(root);
        //        return isSymmetricIterativeWithArray(root);
    }

    private boolean isSymmetricIterativeWithQueue(TreeNode root) {
        if (root == null) return true;

        final Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root.left);
        queue.offer(root.right);
        while (!queue.isEmpty()) {
            final TreeNode left = queue.poll();
            final TreeNode right = queue.poll();

            if (left == null && right == null) continue;
            if (left == null || right == null || left.val != right.val) return false;

            queue.offer(left.left);
            queue.offer(right.right);
            queue.offer(left.right);
            queue.offer(right.left);
        }
        return true;
    }

    private boolean isSymmetricRecursive(TreeNode root) {
        if (root == null) return true;
        return isSymmetricRecursive(root.left, root.right);
    }

    private boolean isSymmetricRecursive(TreeNode left, TreeNode right) {
        if (left != null && right != null) {
            return left.val == right.val &&
                    isSymmetricRecursive(left.left, right.right) &&
                    isSymmetricRecursive(left.right, right.left);
        } else {
            return left == null && right == null;
        }
    }

    private boolean isSymmetricIterativeWithDeque(TreeNode root) {
        if (root == null) return true;

        final Deque<TreeNode> deque = new ArrayDeque<>();

        TreeNode curL = root.left;
        TreeNode curR = root.right;
        while (curL != null || curR != null || !deque.isEmpty()) {
            while (curL != null && curR != null) {
                deque.offerFirst(curL);
                deque.offerLast(curR);
                curL = curL.left;
                curR = curR.right;
            }

            if (curL != null || curR != null) return false;

            curL = deque.pollFirst();
            curR = deque.pollLast();

            if (curL.val != curR.val) {
                return false;
            }

            curL = curL.right;
            curR = curR.left;
        }


        return true;
    }

    /**
     * OOM-prone solution.
     * Can cause OOM on V-shaped deep trees because of array size doubling (2^H size where H is height of the tree).
     */
    private boolean isSymmetricIterativeWithArray(TreeNode root) {
        if (root == null || root.left == null && root.right == null) return true;

        TreeNode[] curLevel = new TreeNode[]{root};
        TreeNode[] nextLevel;
        while (true) {
            for (int i = 0; i < curLevel.length / 2; i++) {
                final TreeNode left = curLevel[i];
                final TreeNode right = curLevel[curLevel.length - i - 1];
                if (left == null && right == null) continue;
                if (left == null || right == null) return false;

                if (left.val != right.val) {
                    return false;
                }
            }

            nextLevel = new TreeNode[curLevel.length * 2];
            boolean hasNextLevel = false;
            for (int i = 0; i < curLevel.length; i++) {
                final TreeNode node = curLevel[i];
                if (node == null) continue;

                if (node.left != null) {
                    hasNextLevel = true;
                    nextLevel[i * 2] = node.left;
                }
                if (node.right != null) {
                    hasNextLevel = true;
                    nextLevel[i * 2 + 1] = node.right;
                }
            }
            if (!hasNextLevel) break;

            curLevel = nextLevel;
        }

        return true;
    }
}
