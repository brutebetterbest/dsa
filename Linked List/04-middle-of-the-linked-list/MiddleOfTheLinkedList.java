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
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;   // moves one node at a time
        ListNode fast = head;   // moves two nodes at a time

        // when fast runs out of room, slow has covered half the list
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;            // even length: the second of the two middles
    }
}
