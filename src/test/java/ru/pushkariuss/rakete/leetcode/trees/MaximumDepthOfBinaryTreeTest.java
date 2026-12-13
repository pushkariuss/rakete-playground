package ru.pushkariuss.rakete.leetcode.trees;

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

    @Test
    @DisplayName("wide balanced tree")
    void testWideBalancedTree() {
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(3,
                                new TreeNode(4,
                                        new TreeNode(5,
                                                new TreeNode(6),
                                                new TreeNode(7)),
                                        new TreeNode(8,
                                                new TreeNode(9),
                                                new TreeNode(10))),
                                new TreeNode(11,
                                        new TreeNode(12,
                                                new TreeNode(13),
                                                new TreeNode(14)),
                                        new TreeNode(15,
                                                new TreeNode(16),
                                                new TreeNode(17)))),
                        new TreeNode(18,
                                new TreeNode(19,
                                        new TreeNode(20,
                                                new TreeNode(21),
                                                new TreeNode(22)),
                                        new TreeNode(23,
                                                new TreeNode(24),
                                                new TreeNode(25))),
                                new TreeNode(26,
                                        new TreeNode(27,
                                                new TreeNode(28),
                                                new TreeNode(29)),
                                        new TreeNode(30,
                                                new TreeNode(31),
                                                new TreeNode(32))))),
                new TreeNode(33,
                        new TreeNode(34,
                                new TreeNode(35,
                                        new TreeNode(36,
                                                new TreeNode(37),
                                                new TreeNode(38)),
                                        new TreeNode(39,
                                                new TreeNode(40),
                                                new TreeNode(41))),
                                new TreeNode(42,
                                        new TreeNode(43,
                                                new TreeNode(44),
                                                new TreeNode(45)),
                                        new TreeNode(46,
                                                new TreeNode(47),
                                                new TreeNode(48)))),
                        new TreeNode(49,
                                new TreeNode(50,
                                        new TreeNode(51,
                                                new TreeNode(52),
                                                new TreeNode(53)),
                                        new TreeNode(54,
                                                new TreeNode(55),
                                                new TreeNode(56))),
                                new TreeNode(57,
                                        new TreeNode(58,
                                                new TreeNode(59),
                                                new TreeNode(60)),
                                        new TreeNode(61,
                                                new TreeNode(62),
                                                new TreeNode(63)))))
        );

        assertEquals(6, solution.maxDepth(root));
    }
}
