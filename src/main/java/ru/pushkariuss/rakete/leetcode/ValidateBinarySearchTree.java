package ru.pushkariuss.rakete.leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Given the root of a binary tree, determine if it is a valid binary search tree (BST).
 * A valid BST is defined as follows:
 * The left subtree of a node contains only nodes with keys strictly less than the node's key.
 * The right subtree of a node contains only nodes with keys strictly greater than the node's key.
 * Both the left and right subtrees must also be binary search trees.
 * <p>
 * Example 1:
 * Input: root = [2,1,3]
 * Output: true
 * <p>
 * Example 2:
 * Input: root = [5,1,4,null,null,3,6]
 * Output: false
 * Explanation: The root node's value is 5 but its right child's value is 4.
 * <p>
 * Constraints:
 * The number of nodes in the tree is in the range [1, 104].
 * -231 <= Node.val <= 231 - 1
 */
public class ValidateBinarySearchTree {
    public boolean isValidBST(TreeNode root) {
//        return isValidRecursive(root, null, null);
        return isValidIterative(root);
    }

    private boolean isValidRecursive(TreeNode node, Integer min, Integer max) {
        if (node == null) return true;

        if (min != null && node.val <= min || max != null && node.val >= max) {
            return false;
        }

        return isValidRecursive(node.left, min, node.val) && isValidRecursive(node.right, node.val, max);
    }

    private boolean isValidIterative(TreeNode node) {
        final Deque<TreeNode> deque = new ArrayDeque<>();
        deque.addFirst(node);
        Integer prev = null;
        while (!deque.isEmpty()) {
            final TreeNode first = deque.getFirst();
            if (first.left != null) {
                deque.addFirst(first.left);
                continue;
            }

            TreeNode cur = deque.pollFirst();
            while (cur != null && cur.right == null) {
                if (prev != null && cur.val <= prev) {
                    return false;
                }
                prev = cur.val;
                cur = deque.pollFirst();
            }
            if (cur != null) {
                if (prev != null && cur.val <= prev) {
                    return false;
                }
                prev = cur.val;
                deque.addFirst(cur.right);
            }
        }

        return true;
    }
}
