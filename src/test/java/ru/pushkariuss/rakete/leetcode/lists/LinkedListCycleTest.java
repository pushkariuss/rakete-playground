package ru.pushkariuss.rakete.leetcode.lists;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListCycleTest {
    private LinkedListCycle solution;

    @BeforeEach
    void setUp() {
        solution = new LinkedListCycle();
    }

    @ParameterizedTest(name = "list=\"{0}\", pos=\"{1}\" -> expected {2}")
    @CsvSource({
            "'3,2,0,-4',1,true",
            "'3,2,-4',2,true",
            "'3,2,5',1,true",
            "'1,2',0,true",
            "'1',-1,false",
    })
    @DisplayName("Standard and corner cases")
    void testCycleCases(@ConvertWith(LinkedListConverter.class) ListNode list, int pos, boolean expected) {
        assertEquals(expected, solution.hasCycle(cycle(list, pos)));
    }

    @Test
    @DisplayName("Empty strings and null")
    void testNullAndEmptyStrings() {
        assertFalse(solution.hasCycle(null));
        assertFalse(solution.hasCycle(new ListNode()));
    }

    private ListNode cycle(ListNode head, int pos) {
        if (pos >= 0) {
            ListNode tail = head;
            ListNode cycle = head;
            while (tail.next != null && cycle.next != null) {
                tail = tail.next;
                if (pos > 0) {
                    cycle = cycle.next;
                    pos--;
                }
            }
            tail.next = cycle;
        }
        return head;
    }
}