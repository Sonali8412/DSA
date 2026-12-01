/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        int length = getLength(head);
        ListNode dummy = new ListNode(0, head);

        for (int step = 1; step < length; step <<= 1) {
            ListNode prev = dummy;
            ListNode curr = dummy.next;

            while (curr != null) {
                ListNode left = curr;
                ListNode right = split(left, step);
                curr = split(right, step);

                prev = merge(left, right, prev);
            }
        }

        return dummy.next;
    }

    private int getLength(ListNode head) {
        int len = 0;
        while (head != null) {
            len++;
            head = head.next;
        }
        return len;
    }

    // Detaches up to `size` nodes starting from `head` and returns the start of the remainder.
    private ListNode split(ListNode head, int size) {
        if (head == null) {
            return null;
        }
        for (int i = 1; i < size && head.next != null; i++) {
            head = head.next;
        }
        ListNode nextStart = head.next;
        head.next = null;
        return nextStart;
    }

    // Merges sorted lists `l1` and `l2` after `prev`, returning the new tail of the merged segment.
    private ListNode merge(ListNode l1, ListNode l2, ListNode prev) {
        ListNode tail = prev;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        tail.next = (l1 != null) ? l1 : l2;
        while (tail.next != null) {
            tail = tail.next;
        }
        return tail;
    }
}