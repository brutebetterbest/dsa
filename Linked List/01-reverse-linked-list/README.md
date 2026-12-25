# 01 · Reverse Linked List

`Linked List` · `Easy` · [LeetCode #206](https://leetcode.com/problems/reverse-linked-list/) · **Pattern: Three pointers (prev, current, next)**

[![Reverse Linked List: the lesson, from brute force to optimal](https://img.youtube.com/vi/ml0vOXT29u4/maxresdefault.jpg)](https://youtu.be/ml0vOXT29u4)

▶ **[Watch the lesson](https://youtu.be/ml0vOXT29u4)** · Quick version: **[Short](https://youtube.com/shorts/8e124KkXVBo)**

> **One-liner:** walk the list once with `prev` and `current`. At each node, save `next = current.next` first, then point `current.next` back at `prev`, and step both forward. When `current` falls off the end, `prev` is the new head. O(n) time, O(1) space.

## Problem

Given the `head` of a singly linked list, reverse it and return the new head. `[1, 2, 3, 4, 5]` becomes `[5, 4, 3, 2, 1]`. The list has 0 to 5000 nodes, with values from −5000 to 5000. Follow-up: can it be done both iteratively and recursively?

## From brute force to optimal

The lesson builds two solutions. Both take O(n) time; the optimal one needs no extra memory. The brute force is folded below; the optimal one, my solution, is the rest of this page.

<details>
<summary><b>1. Brute force: remember every node, then point each one back</b> · O(n) time · O(n) space</summary>

A node only knows the node after it, so walk the list once and keep every node in a list. Now each node can be pointed at the one before it, and the old tail becomes the new head. The list of nodes is n extra slots.

```java
class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null) {
            return null;
        }
        // remember every node, in order
        List<ListNode> nodes = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) {
            nodes.add(node);
        }
        // point each node back at the one before it
        for (int i = nodes.size() - 1; i > 0; i--) {
            nodes.get(i).next = nodes.get(i - 1);
        }
        nodes.get(0).next = null;    // the old head is the new tail
        return nodes.get(nodes.size() - 1);
    }
}
```

</details>

**2. Optimal: flip the pointers in one pass** · O(n) time · O(1) space, explained below.

## Optimal approach: flip one arrow at a time

The brute force remembers every node, but flipping a node's arrow only needs the one node behind it. So walk forward keeping just that one, `prev`:

1. **Start** with `prev = null` (the new tail points at nothing) and `current = head`.
2. **Save the rest:** `next = current.next`. The next step overwrites `current.next`, and without this the rest of the list is lost.
3. **Flip:** `current.next = prev`.
4. **Step forward:** `prev = current`, `current = next`.
5. **Stop** when `current` is null and return `prev`, the old tail.

On `1 → 2 → 3 → 4 → 5`: node 1 points at null, then 2 at 1, 3 at 2, 4 at 3, and 5 at 4. `current` falls off the end, and `prev` is node 5: `5 → 4 → 3 → 2 → 1`.

## Why it works

Before each step, the nodes behind `current` are already reversed, with `prev` at their front, and the nodes from `current` on are untouched. Flipping `current.next` moves one node from the untouched part to the front of the reversed part, so after n steps every node is reversed and `prev` is its head. Saving `next` first is what keeps the untouched part reachable.

## Watch out

- **Save `next` before flipping.** Write `current.next = prev` first and the rest of the list is gone.
- **Return `prev`, not `current`.** At the end, `current` is null.
- **Start `prev` at null,** so the old head, now the tail, points at nothing. Otherwise the list loops.
- **Empty or one-node list:** the loop runs zero or one time, and the answer comes out right with no special case.

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force: remember every node | O(n) | O(n): the list of nodes |
| **Optimal: flip the pointers in one pass** (my solution) | **O(n)**: each node is visited once | **O(1)**: `prev`, `current`, `next` |
| Recursive (another approach, below) | O(n) | O(n): the call stack |

## Recognize it next time

- "Reverse a linked list", "reverse part of it" (LeetCode 92), "reverse in groups of k" (25), "is it a palindrome" (234, reverse the second half): the same three pointers, `prev`, `current` and `next`.
- Any time a pointer is overwritten, save what it pointed at first.

## My solution (optimal) · [`ReverseLinkedList.java`](ReverseLinkedList.java)

```java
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
```

## Another approach: recursion · [`ReverseLinkedListRecursive.java`](ReverseLinkedListRecursive.java)

LeetCode's follow-up. Reverse everything after `head` first; then the node after `head` points back at it, and `head` becomes the tail. The same flip as the loop, done on the way back from the calls. It's O(n) time, but each call waits on the stack, so it's O(n) space: a 5000-node list is 5000 calls deep.

```java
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
```
