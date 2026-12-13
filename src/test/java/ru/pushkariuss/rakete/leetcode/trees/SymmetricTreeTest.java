package ru.pushkariuss.rakete.leetcode.trees;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SymmetricTreeTest {
    private SymmetricTree solution;

    @BeforeEach
    void setUp() {
        solution = new SymmetricTree();
    }

    @Test
    @DisplayName("root = [1,2,2,3,4,4,3] -> true")
    void isSymmetric1() {
        assertTrue(solution.isSymmetric(new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(3),
                        new TreeNode(4)),
                new TreeNode(2,
                        new TreeNode(4),
                        new TreeNode(3)
                )
        )));
    }

    @Test
    @DisplayName("root = [1,2,2,null,3,3] -> true")
    void isSymmetric2() {
        assertTrue(solution.isSymmetric(new TreeNode(1,
                new TreeNode(2,
                        null,
                        new TreeNode(3)),
                new TreeNode(2,
                        new TreeNode(3),
                        null
                )
        )));
    }

    @Test
    @DisplayName("root = [1,2,2,null,3,null,3] -> false")
    void isNotSymmetric1() {
        assertFalse(solution.isSymmetric(new TreeNode(1,
                new TreeNode(2,
                        null,
                        new TreeNode(3)),
                new TreeNode(2,
                        null,
                        new TreeNode(3)
                )
        )));
    }

    @Test
    @DisplayName("root = [1,2,3] -> false")
    void isNotSymmetric2() {
        assertFalse(solution.isSymmetric(new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3)
        )));
    }

    @Test
    @DisplayName("root = [2,3,3,4,5,null,4] -> false")
    void isNotSymmetric3() {
        assertFalse(solution.isSymmetric(new TreeNode(2,
                new TreeNode(3,
                        new TreeNode(4),
                        new TreeNode(5)),
                new TreeNode(3,
                        null,
                        new TreeNode(4)
                )
        )));
    }
}