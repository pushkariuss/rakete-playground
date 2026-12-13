package ru.pushkariuss.rakete.leetcode.trees;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidateBinarySearchTreeTest {

    private ValidateBinarySearchTree solution;

    @BeforeEach
    void setUp() {
        solution = new ValidateBinarySearchTree();
    }

    @Test
    @DisplayName("root = [2,1,3] -> true")
    void testAValidBST1() {
        testAValidBST(new TreeNode(2,
                new TreeNode(1),
                new TreeNode(3)
        ));
    }

    @Test
    @DisplayName("root = [98,-57,null,null,58,31] -> true")
    void testAValidBST2() {
        testAValidBST(new TreeNode(98,
                new TreeNode(-57,
                        null,
                        new TreeNode(58,
                                new TreeNode(31),
                                null)),
                null
        ));
    }

    @Test
    @DisplayName("root = [1,1] -> false")
    void testAnInvalidBST1() {
        testAnInvalidBST(new TreeNode(1,
                new TreeNode(1),
                null
        ));
    }

    @Test
    @DisplayName("root = [5,1,4,null,null,3,6] -> false")
    void testAnInvalidBST2() {
        testAnInvalidBST(new TreeNode(5,
                new TreeNode(1),
                new TreeNode(4,
                        new TreeNode(3),
                        new TreeNode(6))
        ));
    }

    @Test
    @DisplayName("root = [5,4,6,null,null,3,7] -> false")
    void testAnInvalidBST3() {
        testAnInvalidBST(new TreeNode(5,
                new TreeNode(4),
                new TreeNode(6,
                        new TreeNode(3),
                        new TreeNode(7))
        ));
    }

    @Test
    @DisplayName("root = [45,42,null,null,44,43,null,41] -> false")
    void testAnInvalidBST4() {
        testAnInvalidBST(new TreeNode(45,
                new TreeNode(42,
                        null,
                        new TreeNode(44,
                                new TreeNode(43,
                                        new TreeNode(41),
                                        null),
                                null
                        )),
                null
        ));
    }

    @Test
    @DisplayName("(root == null) -> true")
    void testNullTree() {
        assertTrue(solution.isValidBST(null));
    }

    @Test
    @DisplayName("single node Integer.MIN_VALUE -> true")
    void testSingleMinNode() {
        assertTrue(solution.isValidBST(new TreeNode(Integer.MIN_VALUE)));
    }

    @Test
    @DisplayName("Boundaries of int: [-2147483648, null, 2147483647] -> true")
    void testMinMaxBoundsValid() {
        TreeNode root = new TreeNode(
                Integer.MIN_VALUE,
                null,
                new TreeNode(Integer.MAX_VALUE)
        );
        assertTrue(solution.isValidBST(root));
    }

    @Test
    @DisplayName("Minimum duplicate: [-2147483648, -2147483648] -> false")
    void testDuplicateMinInvalid() {
        TreeNode root = new TreeNode(
                Integer.MIN_VALUE,
                new TreeNode(Integer.MIN_VALUE),
                null
        );
        assertFalse(solution.isValidBST(root));
    }

    @Test
    @DisplayName("Violation after MAX_VALUE on the right: [2147483647, null, 2147483647] -> false")
    void testDuplicateMaxInvalid() {
        TreeNode root = new TreeNode(
                Integer.MAX_VALUE,
                null,
                new TreeNode(Integer.MAX_VALUE)
        );
        assertFalse(solution.isValidBST(root));
    }


    private void testAValidBST(TreeNode root) {
        assertTrue(solution.isValidBST(root));
    }

    private void testAnInvalidBST(TreeNode root) {
        assertFalse(solution.isValidBST(root));
    }

}