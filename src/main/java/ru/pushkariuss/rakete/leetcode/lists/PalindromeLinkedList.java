package ru.pushkariuss.rakete.leetcode.lists;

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
 * The number of nodes in the list is in the range [1, 105].
 * 0 <= Node.val <= 9
 * <p>
 * Follow up: Could you do it in O(n) time and O(1) space?
 */
public class PalindromeLinkedList {

    public boolean isPalindrome(ListNode head) {
//        return isPalindromeWithList(head);
//        return isPalindromeRecursive(head);
        return isPalindromeWithReverse(head);
    }

    private boolean isPalindromeWithList(ListNode head) {
        if (head == null) return false;
        if (head.next == null) return true;

        int size = 1;
        ListNode cur = head;
        while (cur.next != null) {
            size++;
            cur = cur.next;
        }
        final int[] list = new int[size];
        while (head != null) {
            list[--size] = head.val;
            head = head.next;
        }
        for (int x = 0; x < list.length / 2; x++) {
            if (list[x] != list[(list.length - x - 1)]) {
                return false;
            }
        }
        return true;
    }

    private boolean isPalindromeRecursive(ListNode head) {
        if (head == null) return false;
        if (head.next == null) return true;

        return isPalindromeRecursive(new ListNode[]{head}, head);
    }

    private boolean isPalindromeRecursive(ListNode[] head, ListNode current) {
        boolean palindrome = true;
        if (current.next != null) {
            palindrome = isPalindromeRecursive(head, current.next);
        }
        if (!palindrome) {
            return false;
        } else {
            final boolean matches = head[0].val == current.val;
            head[0] = head[0].next;
            return matches;
        }
    }

    private boolean isPalindromeWithReverse(ListNode head) {
        if (head == null) return false;
        if (head.next == null) return true;

        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode secondHalf = reverseList(slow);

        ListNode p1 = head;
        ListNode p2 = secondHalf;
        boolean palindrome = true;
        while (p2 != null) {
            if (p1.val != p2.val) {
                palindrome = false;
                break;
            }
            p1 = p1.next;
            p2 = p2.next;
        }

        reverseList(secondHalf);

        return palindrome;
    }

    private ListNode reverseList(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            final ListNode temp = current;
            current = current.next;
            temp.next = previous;
            previous = temp;
        }
        return previous;
    }
}
