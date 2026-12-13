package ru.pushkariuss.rakete.leetcode.lists;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ReverseLinkedListTest {
    private ReverseLinkedList solution;

    @BeforeEach
    void setUp() {
        solution = new ReverseLinkedList();
    }

    @ParameterizedTest(name = "list=\"{0}\" -> expected {1}")
    @CsvSource({
            "'0','0'",
            "'1','1'",
            "'1,2,3','3,2,1'",
            "'1,2,3,4','4,3,2,1'",
    })
    @DisplayName("Standard and corner cases")
    void testReversionCases(@ConvertWith(LinkedListConverter.class) ListNode list,
                      @ConvertWith(LinkedListConverter.class) ListNode expected) {
        assertEquals(expected, solution.reverseList(list));
    }

    @Test
    @DisplayName("Empty strings and null")
    void testNullAndEmptyStrings() {
        assertNull(solution.reverseList(null));
        assertEquals(new ListNode(), solution.reverseList(new ListNode()));
    }

}
