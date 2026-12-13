package ru.pushkariuss.rakete.leetcode.lists;

import org.junit.jupiter.params.converter.SimpleArgumentConverter;

import java.util.Arrays;

class LinkedListConverter extends SimpleArgumentConverter {
    @Override
    protected ListNode convert(Object source, Class<?> targetType) {
        final String str = source != null ? source.toString() : "";
        ListNode list = new ListNode();

        if (str.isEmpty()) return list;

        int[] ints = Arrays.stream(str.split(",", -1))
                .mapToInt(Integer::valueOf)
                .toArray();

        if (ints.length == 0) return list;

        final ListNode head = list;
        for (int i = 0; i < ints.length; i++) {
            list.val = ints[i];
            if (i < ints.length - 1) {
                list.next = new ListNode();
                list = list.next;
            }
        }
        return head;
    }
}
