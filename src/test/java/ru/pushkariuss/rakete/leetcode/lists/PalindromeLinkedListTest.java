package ru.pushkariuss.rakete.leetcode.lists;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeLinkedListTest {
    private PalindromeLinkedList solution;

    @BeforeEach
    void setUp() {
        solution = new PalindromeLinkedList();
    }

    @ParameterizedTest(name = "list=\"{0}\" -> expected {1}")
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
    void testPalindromeCases(@ConvertWith(LinkedListConverter.class) ListNode list, boolean expected) {
        assertEquals(expected, solution.isPalindrome(list));
    }

    @Test
    @DisplayName("Empty strings and null")
    void testNullAndEmptyStrings() {
        assertFalse(solution.isPalindrome(null));
        assertTrue(solution.isPalindrome(new ListNode()));
    }

}