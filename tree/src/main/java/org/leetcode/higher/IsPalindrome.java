package org.leetcode.higher;

import org.leetcode.dto.Instance;
import org.leetcode.dto.ListNode;

public class IsPalindrome {

    private static ListNode newHead = new ListNode();

    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        ListNode fast = head;
        ListNode slow = head;
        ListNode lastNode = null;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        lastNode = slow.next;
        slow.next = null;
        ListNode listNode = reverseListNode(lastNode);
        listNode.next = null;
        while(newHead.next != null) {
            if (newHead.next.val != head.val) {
                return false;
            }
            newHead = newHead.next;
            head = head.next;
        }
        return true;
    }

    public ListNode reverseListNode(ListNode head) {
        if (head.next == null) {
            newHead.next = head;
            return head;
        }
        ListNode node = reverseListNode(head.next);
        node.next = head;
        return head;
    }

    public static void main(String[] args) {
        IsPalindrome isPalindrome = new IsPalindrome();
        boolean palindrome = isPalindrome.isPalindrome(Instance.getReverseInstanceListNode2());
        System.out.println(palindrome);
    }
}
