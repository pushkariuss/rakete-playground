package ru.pushkariuss.rakete.leetcode.trees;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConvertSortedArrayToBinarySearchTreeTest {

    private ConvertSortedArrayToBinarySearchTree solution;

    @BeforeEach
    void setUp() {
        solution = new ConvertSortedArrayToBinarySearchTree();
    }

    @Test
    @DisplayName("nums = [-10,-3,0,5,9] -> [0,-3,9,-10,null,5]")
    void testStandardTree() {
        assertEquals(new TreeNode(0,
                        new TreeNode(-10,
                                null,
                                new TreeNode(-3)),
                        new TreeNode(5,
                                null,
                                new TreeNode(9))
                ),
                solution.sortedArrayToBST(new int[]{-10, -3, 0, 5, 9}));
    }

    @Test
    @DisplayName("nums = [1,3] -> [1,null,3]")
    void testTwoElementsTree() {
        assertEquals(new TreeNode(1,
                        null,
                        new TreeNode(3)
                ),
                solution.sortedArrayToBST(new int[]{1, 3}));
    }
}