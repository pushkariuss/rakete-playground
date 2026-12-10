package ru.pushkariuss.rakete.leetcode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MaximumDepthOfBinaryTreeTest {

    private MaximumDepthOfBinaryTree solution;

    @BeforeEach
    void setUp() {
        solution = new MaximumDepthOfBinaryTree();
    }

    @Test
    @DisplayName("tree [3,9,20,null,null,15,7] -> depth 3")
    void testStandardTree() {
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );

        assertEquals(3, solution.maxDepth(root));
    }

    @Test
    @DisplayName("tree [1,null,2] -> depth 2")
    void testRightSkewedTwoNodes() {
        TreeNode root = new TreeNode(1, null, new TreeNode(2));

        assertEquals(2, solution.maxDepth(root));
    }

    @Test
    @DisplayName("empty tree (root == null) -> depth 0")
    void testEmptyTree() {
        assertEquals(0, solution.maxDepth(null));
    }

    @Test
    @DisplayName("root only tree -> depth 1")
    void testSingleNodeTree() {
        TreeNode root = new TreeNode(42);

        assertEquals(1, solution.maxDepth(root));
    }

    @Test
    @DisplayName("bamboo-tree -> depth 4")
    void testLeftSkewedTree() {
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(3,
                                new TreeNode(4),
                                null),
                        null),
                null
        );

        assertEquals(4, solution.maxDepth(root));
    }

    @Test
    @DisplayName("unbalanced tree with deep branch")
    void testUnbalancedTreeWithNegativeValues() {
        TreeNode root = new TreeNode(-10,
                new TreeNode(-5, new TreeNode(0), null),
                new TreeNode(-20, null, new TreeNode(-30, new TreeNode(-40), null))
        );

        assertEquals(4, solution.maxDepth(root));
    }
}
