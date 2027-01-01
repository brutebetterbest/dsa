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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);   // sits before head, so removing head needs no special case

        ListNode behind = dummy;
        ListNode ahead = dummy;

        // give ahead an n-node head start
        for (int i = 0; i < n; i++) {
            ahead = ahead.next;
        }

        // move together until ahead stands on the last node
        while (ahead.next != null) {
            behind = behind.next;
            ahead = ahead.next;
        }

        // behind is now just before the nth node from the end
        behind.next = behind.next.next;
        return dummy.next;
    }
}
