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
        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next;    // save the rest before flipping
            current.next = prev;             // point current back
            prev = current;
            current = next;
        }
        return prev;
    }
}
