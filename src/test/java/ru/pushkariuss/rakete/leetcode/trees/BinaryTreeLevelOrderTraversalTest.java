package ru.pushkariuss.rakete.leetcode.trees;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeLevelOrderTraversalTest {
    private BinaryTreeLevelOrderTraversal solution;

    @BeforeEach
    void setUp() {
        solution = new BinaryTreeLevelOrderTraversal();
    }

    @Test
    @DisplayName("root = [3,9,20,null,null,15,7] -> [[3],[9,20],[15,7]]")
    void testStandardTree() {
        assertEquals(List.of(List.of(3), List.of(9, 20), List.of(15, 7)),
                solution.levelOrder(new TreeNode(3,
                        new TreeNode(9),
                        new TreeNode(20, new TreeNode(15), new TreeNode(7))
                )));
    }

    @Test
    @DisplayName("root = [1] -> [[1]]")
    void testSingleNodeTree() {
        assertEquals(List.of(List.of(1)), solution.levelOrder(new TreeNode(1)));
    }

    @Test
    @DisplayName("root = [] -> []")
    void testEmptyTree() {
        assertEquals(List.of(), solution.levelOrder(null));
    }

    @Test
    @DisplayName("left handed tree: [1,2,null,3,null,4] -> [[1],[2],[3],[4]]")
    void testLeftSkewedTree() {
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(3,
                                new TreeNode(4),
                                null),
                        null),
                null
        );

        assertEquals(
                List.of(List.of(1), List.of(2), List.of(3), List.of(4)),
                solution.levelOrder(root)
        );
    }

    @Test
    @DisplayName("unsymmetric tree with gaps and negatives")
    void testAsymmetricTreeWithNegativeValues() {
        TreeNode root = new TreeNode(-10,
                new TreeNode(-20, null, new TreeNode(0)),
                new TreeNode(30, new TreeNode(-1000), new TreeNode(1000))
        );

        assertEquals(
                List.of(
                        List.of(-10),
                        List.of(-20, 30),
                        List.of(0, -1000, 1000)
                ),
                solution.levelOrder(root)
        );
    }

}