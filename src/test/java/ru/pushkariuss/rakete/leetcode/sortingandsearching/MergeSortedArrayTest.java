package ru.pushkariuss.rakete.leetcode.sortingandsearching;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MergeSortedArrayTest {

    private MergeSortedArray solution;

    @BeforeEach
    void setUp() {
        solution = new MergeSortedArray();
    }

    @Test
    @DisplayName("nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3 -> [1,2,2,3,5,6]")
    void mergesInterleavedElements() {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};
        solution.merge(nums1, 3, nums2, nums2.length);
        assertArrayEquals(new int[]{1, 2, 2, 3, 5, 6}, nums1);
    }


    @Test
    @DisplayName("nums1 = [4,5,6,0,0,0], m = 3, nums2 = [1,2,3], n = 3 -> [1,2,3,4,5,6]")
    void prependsAllElementsWhenSecondArrayIsSmaller() {
        int[] nums1 = {4, 5, 6, 0, 0, 0};
        int[] nums2 = {1, 2, 3};
        solution.merge(nums1, 3, nums2, nums2.length);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, nums1);
    }

    @Test
    @DisplayName("nums1 = [1,2,3,0,0,0], m = 3, nums2 = [4,5,6], n = 3 -> [1,2,3,4,5,6]")
    void appendsAllElementsWhenSecondArrayIsLarger() {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {4, 5, 6};
        solution.merge(nums1, 3, nums2, nums2.length);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, nums1);
    }

    @Test
    @DisplayName("nums1 = [1,2,4,5,6,0], m = 5, nums2 = [3], n = 1 -> [1,2,3,4,5,6]")
    void insertsSingleElementIntoMiddle() {
        int[] nums1 = {1, 2, 4, 5, 6, 0};
        int[] nums2 = {3};
        solution.merge(nums1, 5, nums2, nums2.length);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, nums1);
    }

    @Test
    @DisplayName("nums1 = [0,0,3,0,0,0,0,0,0], m = 3, nums2 = [-1,1,1,1,2,3], n = 6 -> [-1,0,0,1,1,1,2,3,3]")
    void exhaustsFirstArrayBeforeSecondWithNegatives() {
        int[] nums1 = {0, 0, 3, 0, 0, 0, 0, 0, 0};
        int[] nums2 = {-1, 1, 1, 1, 2, 3};
        solution.merge(nums1, 3, nums2, nums2.length);
        assertArrayEquals(new int[]{-1, 0, 0, 1, 1, 1, 2, 3, 3}, nums1);
    }

    @Test
    @DisplayName("nums1 = [-1,0,0,0,3,0,0,0,0,0,0], m = 5, nums2 = [-1,-1,0,0,1,2], n = 6 -> [-1,-1,-1,0,0,0,0,0,1,2,3]")
    void handlesMultipleDuplicatesAtBoundaries() {
        int[] nums1 = {-1, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0};
        int[] nums2 = {-1, -1, 0, 0, 1, 2};
        solution.merge(nums1, 5, nums2, nums2.length);
        assertArrayEquals(new int[]{-1, -1, -1, 0, 0, 0, 0, 0, 1, 2, 3}, nums1);
    }

    @Test
    @DisplayName("nums1 = [-1,0,0,3,3,3,0,0,0], m = 6, nums2 = [1,2,2], n = 3 -> [-1,0,0,1,2,2,3,3,3]")
    void exhaustsSecondArrayBeforeFirst() {
        int[] nums1 = {-1, 0, 0, 3, 3, 3, 0, 0, 0};
        int[] nums2 = {1, 2, 2};
        solution.merge(nums1, 6, nums2, nums2.length);
        assertArrayEquals(new int[]{-1, 0, 0, 1, 2, 2, 3, 3, 3}, nums1);

    }

    @Test
    @DisplayName("nums1 = [1], m = 1, nums2 = [], n = 1 -> [1]")
    void keepsFirstArrayUnchangedWhenSecondIsEmpty() {
        int[] nums1 = {1};
        int[] nums2 = {};
        solution.merge(nums1, 1, nums2, nums2.length);
        assertArrayEquals(new int[]{1}, nums1);
    }

    @Test
    @DisplayName("nums1 = [0], m = 0, nums2 = [1], n = 1 -> [1]")
    void copiesSecondArrayWhenFirstHasNoElements() {
        int[] nums1 = {0};
        int[] nums2 = {1};
        solution.merge(nums1, 0, nums2, nums2.length);
        assertArrayEquals(new int[]{1}, nums1);
    }

    @Test
    @DisplayName("identical: nums1 = [2,2], m = 2, nums2 = [2,2], n = 2 -> [2,2,2,2]")
    void mergesIdenticalArrays() {
        int[] nums1 = {2, 2, 0, 0};
        int[] nums2 = {2, 2};
        solution.merge(nums1, 2, nums2, 2);
        assertArrayEquals(new int[]{2, 2, 2, 2}, nums1);
    }

    @Test
    @DisplayName("boundaries: -10^9 и 10^9")
    void mergesExtremeConstraintValues() {
        int[] nums1 = {-1_000_000_000, 1_000_000_000, 0, 0};
        int[] nums2 = {-1_000_000_000, 1_000_000_000};
        solution.merge(nums1, 2, nums2, 2);
        assertArrayEquals(new int[]{-1_000_000_000, -1_000_000_000, 1_000_000_000, 1_000_000_000}, nums1);
    }

    @Test
    @DisplayName("invalid input")
    void throwsExceptionOnInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> solution.merge(new int[]{1, 0}, -1, new int[]{1}, 1));
        assertThrows(IllegalArgumentException.class, () -> solution.merge(new int[]{1, 0}, 1, new int[]{1}, -1));
        assertThrows(IllegalArgumentException.class, () -> solution.merge(new int[]{1}, 1, new int[]{1}, 1));
        assertThrows(IllegalArgumentException.class, () -> solution.merge(new int[]{1, 0}, 1, new int[]{1, 2}, 1));
    }

}