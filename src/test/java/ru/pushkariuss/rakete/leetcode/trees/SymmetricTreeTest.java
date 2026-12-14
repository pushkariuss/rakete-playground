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
    @DisplayName("single node -> true")
    void isSingleNodeSymmetric() {
        assertTrue(solution.isSymmetric(new TreeNode(1)));
    }

    @Test
    @DisplayName("empty (null) -> true")
    void isNullTreeSymmetric() {
        assertTrue(solution.isSymmetric(null));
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
    @DisplayName("symmetric with negative and zero -> true")
    void isSymmetricWithNegativeAndZeroValues() {
        TreeNode root = new TreeNode(0,
                new TreeNode(-50, new TreeNode(-100), new TreeNode(100)),
                new TreeNode(-50, new TreeNode(100), new TreeNode(-100))
        );
        assertTrue(solution.isSymmetric(root));
    }

    @Test
    @DisplayName("V-shaped tree (OOM-check) -> true")
    void isDeepVShapedTreeSymmetric() {
        TreeNode leftBranch = new TreeNode(2);
        TreeNode rightBranch = new TreeNode(2);
        TreeNode curL = leftBranch;
        TreeNode curR = rightBranch;

        // 2 symmetric branches with the height of 40
        for (int i = 0; i < 40; i++) {
            curL.left = new TreeNode(i);
            curR.right = new TreeNode(i);
            curL = curL.left;
            curR = curR.right;
        }

        TreeNode root = new TreeNode(1, leftBranch, rightBranch);
        assertTrue(solution.isSymmetric(root));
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