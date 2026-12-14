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
    @DisplayName("root = [] -> [[1]]")
    void testEmptyTree() {
        assertEquals(List.of(), solution.levelOrder(null));
    }
}