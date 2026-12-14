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
    @DisplayName("nums = [-10,-3,0,5,9] -> [0,-10,5,null,-3,null,9]")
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

    @Test
    @DisplayName("nums = [1] -> [1]")
    void testSingleElementTree() {
        assertEquals(new TreeNode(1),
                solution.sortedArrayToBST(new int[]{1}));
    }

    @Test
    @DisplayName("empty and null -> null")
    void testEmptyAndNullArray() {
        assertNull(solution.sortedArrayToBST(null));
        assertNull(solution.sortedArrayToBST(new int[]{}));
    }
}