/**
 * Definition for singly-linked list (LeetCode provides it).
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;   // moves one node at a time
        ListNode fast = head;   // moves two nodes at a time

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {     // fast lapped slow: the list loops
                return true;
            }
        }
        return false;               // fast fell off the end: no loop
    }
}
