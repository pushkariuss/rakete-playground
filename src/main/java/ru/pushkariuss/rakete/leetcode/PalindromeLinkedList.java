package ru.pushkariuss.rakete.leetcode;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
        if (head == null) return false;
        if (head.next == null) return true;
//        return isPalindromeWithList(head);
        return isPalindromeRecursive(new ListNode[]{head}, head);
    }

    private boolean isPalindromeWithList(ListNode head) {
        final List<Integer> list = new ArrayList<>();
        while (head != null) {
            list.add(head.val);
            head = head.next;
        }
        for (int x = 0; x < list.size() / 2; x++) {
            if (!Objects.equals(list.get(x), list.get(list.size() - x - 1))) {
                return false;
            }
        }
        return true;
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
}
