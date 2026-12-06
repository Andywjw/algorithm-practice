package org.leetcode.basicskills;

import org.leetcode.dto.Instance;
import org.leetcode.dto.ListNode;

public class LinkedListReverse {

    private static ListNode newHead = new ListNode();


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
        ListNode head = Instance.getInstanceListNode();
        LinkedListReverse linkedListReverse = new LinkedListReverse();
        ListNode listNode = linkedListReverse.reverseListNode(head);
        listNode.next = null;
        while (newHead != null) {
            System.out.println(newHead.val);
            newHead = newHead.next;
        }
    }
}
