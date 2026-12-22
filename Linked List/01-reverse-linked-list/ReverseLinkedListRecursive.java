/**
 * Definition for singly-linked list (LeetCode provides it).
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;    // an empty or one-node list is already reversed
        }
        ListNode newHead = reverseList(head.next);    // reverse everything after head
        head.next.next = head;    // the node after head points back at it
        head.next = null;         // head is now the tail

        return newHead;
    }
}
