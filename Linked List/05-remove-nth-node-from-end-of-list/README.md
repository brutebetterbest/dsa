# 05 · Remove Nth Node From End of List

`Linked List` · `Medium` · [LeetCode #19](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) · **Pattern: Two pointers with an n-node gap + dummy node**

> **One-liner:** put a `dummy` before `head` and start `behind` and `ahead` on it. Move `ahead` `n` nodes first, then move both one node at a time until `ahead` is on the last node. The gap is still `n`, so `behind` is just before the nth node from the end: unlink it with `behind.next = behind.next.next` and return `dummy.next`. O(L) time, O(1) space, one pass.

## Problem

Given the `head` of a linked list, remove the `n`th node from the end of the list and return its head. `1 → 2 → 3 → 4 → 5` with `n = 2` removes the 4 and returns `1 → 2 → 3 → 5`; `[1]` with `n = 1` returns an empty list; `[1, 2]` with `n = 1` returns `[1]`. The list has 1 to 30 nodes, and `1 ≤ n ≤ length`. Follow-up: can you do it in one pass?

## From brute force to optimal

The lesson builds two solutions. The brute force is folded below; the optimal one, my solution, is the rest of this page.

<details>
<summary><b>1. Brute force: copy the nodes into a list, unlink by index</b> · O(L) time · O(L) space</summary>

A singly linked list can't walk backwards or jump to an index, so copy every node into an `ArrayList`, which can. With `L` nodes, the nth from the end is at index `L - n`, and the node before it is at `L - n - 1`: on `1 → 2 → 3 → 4 → 5` with `n = 2`, that's index 3 (the 4) and index 2 (the 3). If `L - n` is 0, the node to remove is the head itself, so return `head.next`. The list costs O(L) extra space.

```java
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        List<ListNode> nodes = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) {
            nodes.add(node);
        }
        int target = nodes.size() - n;          // index of the node to remove
        if (target == 0) {
            return head.next;                   // removing the head
        }
        ListNode before = nodes.get(target - 1);
        before.next = before.next.next;
        return head;
    }
}
```

</details>

**2. Optimal: two pointers with an n-node gap, one pass** · O(L) time · O(1) space, explained below.

## What if you count the nodes first?

Counting first drops the extra list: walk once to count `L`, then walk `L - n` steps from a `dummy` node placed before the head, which stops on the node just before the target. That's also O(L) time and O(1) space, but it walks the list twice, and the second walk can't start until the count is done. The gap below reaches the same node in a single walk, without ever knowing `L`.

<details>
<summary>Count, then walk · O(L) time · O(1) space · two passes</summary>

```java
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) {
            length++;
        }
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        for (int step = 0; step < length - n; step++) {
            before = before.next;
        }
        before.next = before.next.next;
        return dummy.next;
    }
}
```

</details>

## Optimal approach: keep a gap of n between two pointers

Stand at the end of the list and look back: the node just before the target is exactly `n` nodes behind the last node. On `1 → 2 → 3 → 4 → 5` with `n = 2`, the last node is 5, and two nodes back is the 3, right before the 4 we want to remove.

So if one pointer stands on the last node and the other is `n` nodes behind it, the back one is exactly where we need it. Two pointers that each move one node per step keep the same gap the whole way. So create the gap at the start:

1. **Put a `dummy` before `head`,** and start `behind` and `ahead` on it.
2. **Give `ahead` a head start of `n` nodes.** Now the gap is `n`.
3. **While `ahead.next` exists,** move both one node. The gap stays `n`.
4. **When `ahead` is on the last node,** `behind` is just before the target: `behind.next = behind.next.next`.

On `1 → 2 → 3 → 4 → 5` with `n = 2`: the head start moves `ahead` from the dummy to 1, then to 2. Then together: `behind` 1, `ahead` 3; `behind` 2, `ahead` 4; `behind` 3, `ahead` 5. `ahead.next` is null, so the loop stops. `behind` is on 3, so `3.next` skips the 4 and points at 5: `1 → 2 → 3 → 5`.

## Why it works

Number the dummy 0 and the nodes 1 to `L`. After the head start, `ahead` is on node `n`. It needs `L - n` more steps to reach the last node, node `L`, and `behind` takes the same `L - n` steps from the dummy, so it stops on node `L - n`. The node after it, node `L - n + 1`, is the nth from the end. It's the same node the count-then-walk finds, but the head start measures `L - n` for us, with no count.

## What if `n` equals the length?

Then the node to remove is the head, and the node before it is the dummy. On `1 → 2 → 3 → 4 → 5` with `n = 5`, the head start takes `ahead` all the way to 5, which has no next, so the loop never runs and `behind` is still on the dummy. `dummy.next = dummy.next.next` drops the 1, and `dummy.next` is the new head, 2. Without the dummy there's no node before the head, and this case would need its own `if`. That's also why the method returns `dummy.next`, not `head`: `head` may be the node just removed.

## Watch out

- **Stop when `ahead` is on the last node, not when it falls off.** If the loop ran while `ahead != null`, `behind` would land on the target itself, and a singly linked list can't step back to the node before it.
- **Start both pointers on the dummy, not on `head`,** so `behind` can stop before the head when `n` equals the length.
- **One node, `n = 1`:** `behind` stays on the dummy, `dummy.next` becomes null, and the answer is an empty list.

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force: copy the nodes into a list | O(L) | O(L): the list of nodes |
| Count, then walk | O(L), two passes | O(1) |
| **Optimal: two pointers with an n-node gap** (my solution) | **O(L)**, one pass: `ahead` walks the list once | **O(1)**: the dummy and two pointers |

## Recognize it next time

- "nth from the end", "kth from the end", "the last k nodes": give one pointer a k-node head start and move both until it reaches the end. Swapping Nodes in a Linked List (LeetCode 1721) and Rotate List (61) use the same gap.
- The head might change → put a `dummy` node before it, as in Merge Two Sorted Lists (21), so removing or replacing the head needs no special case.
- It's a cousin of the slow and fast pointers in Middle of the Linked List (876): there the pointers move at different speeds; here they move at the same speed with a fixed gap.

## My solution (optimal) · [`RemoveNthNodeFromEndOfList.java`](RemoveNthNodeFromEndOfList.java)

```java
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
```
