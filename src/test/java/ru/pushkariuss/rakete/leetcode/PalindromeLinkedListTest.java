package ru.pushkariuss.rakete.leetcode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Given the head of a singly linked list, return true if it is a palindrome or false otherwise.
 * <p>
 * Example 1:
 * Input: head = [1,2,2,1]
 * Output: true
 * <p>
 * Example 2:
 * Input: head = [1,2]
 * Output: false
 * <p>
 * Constraints:
 * <p>
 * The number of nodes in the list is in the range [1, 105].
 * 0 <= Node.val <= 9
 * <p>
 * Follow up: Could you do it in O(n) time and O(1) space?
 */
class PalindromeLinkedListTest {
    private PalindromeLinkedList solution;

    @BeforeEach
    void setUp() {
        solution = new PalindromeLinkedList();
    }

    @ParameterizedTest(name = "strs=\"{0}\" -> expected {1}")
    @CsvSource({
            "'1',true",

            "'1,2,3,2,1',true",
            "'3,2,1,2,3',true",
            "'1,2,2,1',true",
            "'2,1,1,2',true",

            "'1,2,3',false",
            "'1,2,3,4',false",
            "'1,2,1,2',false",
            "'1,1,2',false",
    })
    @DisplayName("Standard and corner cases")
    void testLcpCases(@ConvertWith(LinkedListConverter.class) ListNode list, boolean expected) {
        assertEquals(expected, solution.isPalindrome(list));
    }

    @Test
    @DisplayName("Empty strings and null")
    void testNullAndEmptyStrings() {
        assertFalse(solution.isPalindrome(null));
        assertTrue(solution.isPalindrome(new ListNode()));
    }

}