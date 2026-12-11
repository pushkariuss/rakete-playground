package ru.pushkariuss.rakete.leetcode;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Queue;
import java.util.function.Predicate;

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
        if (root == null) return true;

        return hasValidLeftBST(root, null) && hasValidRightBST(root, null);
    }

    private boolean hasValidLeftBST(TreeNode node, TreeNode root) {
        if (node == null) return true;

        return (node.left == null || node.val > node.left.val && (root == null || node.left.val < root.val)) &&
                (node.right == null || node.val < node.right.val && (root == null || node.right.val < root.val)) &&
                (root == null || hasValidLeftBST(node.left, root)) &&
                (root == null || hasValidLeftBST(node.right, root)) &&
                hasValidLeftBST(node.left, node) &&
                hasValidRightBST(node.right, node);
    }

    private boolean hasValidRightBST(TreeNode node, TreeNode root) {
        if (node == null) return true;

        return (node.left == null || node.val > node.left.val && (root == null || node.left.val > root.val)) &&
                (node.right == null || node.val < node.right.val && (root == null || node.right.val > root.val)) &&
                (root == null || hasValidRightBST(node.left, root)) &&
                (root == null || hasValidRightBST(node.right, root)) &&
                hasValidLeftBST(node.left, node) &&
                hasValidRightBST(node.right, node);
    }
}
