package ru.pushkariuss.rakete.leetcode.lists;

public class ReverseLinkedList {

    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
//        return doReverseRecursive(head);
        return doReverseIterative(null, head);
    }

    private ListNode doReverseRecursive(ListNode head) {
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        doReverseRecursive(null, head);

        return tail;
    }

    private void doReverseRecursive(ListNode previous, ListNode current) {
        if (current.next != null) {
            doReverseRecursive(current, current.next);
        }
        current.next = previous;
    }

    private ListNode doReverseIterative(ListNode previous, ListNode current) {
        while (current != null) {
            final ListNode temp = current;
            current = current.next;
            temp.next = previous;
            previous = temp;
        }
        return previous;
    }

}
