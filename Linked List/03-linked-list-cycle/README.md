# 03 · Linked List Cycle

`Linked List` · `Easy` · [LeetCode #141](https://leetcode.com/problems/linked-list-cycle/) · **Pattern: Floyd's cycle detection (slow and fast pointers)**

[![Linked List Cycle: the lesson, from brute force to optimal](https://img.youtube.com/vi/0NTJmd6JdLY/maxresdefault.jpg)](https://youtu.be/0NTJmd6JdLY)

▶ **[Watch the lesson](https://youtu.be/0NTJmd6JdLY)** · Quick version: **[Short](https://youtube.com/shorts/hzMWAE3-E64)**

> **One-liner:** start `slow` and `fast` at the head. Each step, `slow` moves one node and `fast` moves two. If `fast` falls off the end, there's no loop. If there is a loop, `fast` gains one node on `slow` every step inside it, so it catches `slow` from behind: `slow == fast` means a cycle. O(n) time, O(1) space.

## Problem

Given `head`, the head of a linked list, return `true` if the list has a cycle: some node whose `next` points back to a node earlier in the list, so following `next` never ends. Otherwise return `false`. LeetCode draws the loop with `pos`, the index the tail connects back to (−1 for no loop), but `pos` isn't passed in. For `3 → 2 → 0 → −4` with the tail pointing back to the 2 (`pos = 1`), the answer is `true`. The list has 0 to 10⁴ nodes. Follow-up: use O(1) memory.

## From brute force to optimal

The lesson builds two solutions. The brute force is folded below; the optimal one, my solution, is the rest of this page.

<details>
<summary><b>1. Brute force: remember every node you visit</b> · O(n) time · O(n) space</summary>

Walk the list and keep every node in a `HashSet`. A loop means you'll come back to a node you've already been at; reaching null means there's no loop. Each node is checked and stored once, but the set grows to hold all n nodes.

```java
public class Solution {
    public boolean hasCycle(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        ListNode current = head;
        while (current != null) {
            if (visited.contains(current)) {    // been here before: the list loops
                return true;
            }
            visited.add(current);
            current = current.next;
        }
        return false;                           // reached the end: no loop
    }
}
```

</details>

**2. Optimal: Floyd's algorithm, a slow and a fast pointer** · O(n) time · O(1) space, explained below.

## Optimal approach: a faster runner laps a slower one on a loop

Two runners on a straight road never meet again once the faster one is ahead. On a circular track, the faster one comes round and catches the slower one from behind. So send two pointers down the list:

1. **Start** `slow` and `fast` at `head`.
2. **Each step,** `slow` moves one node and `fast` moves two.
3. **If `fast` (or `fast.next`) is null,** `fast` ran off the end, so there's no loop: return `false`.
4. **If `slow == fast` after a step,** `fast` has lapped `slow` inside a loop: return `true`.

On `3 → 2 → 0 → −4`, with `−4` pointing back to `2`: after step 1, `slow` is on 2 and `fast` on 0. After step 2, `slow` is on 0 and `fast` has gone `−4 → 2`. After step 3, `slow` is on −4 and `fast` has gone `0 → −4`: they meet, so the answer is `true`.

## Why it works

- **No loop:** `fast` reaches the end after about n/2 steps and the loop stops.
- **A loop:** `slow` enters it within n steps. From then on, `fast` is somewhere ahead of `slow` on the loop. Each step, `fast` moves two and `slow` moves one, so the gap between them shrinks by exactly one node. It can't skip past zero, so `fast` lands exactly on `slow` within one trip round the loop.
- Either way it's O(n) steps, and the only memory is the two pointers.

## Watch out

- **Check `fast != null && fast.next != null`, in that order.** `fast` jumps two nodes, so both must exist, and reading `fast.next` first would throw on an empty list.
- **Move first, then compare.** Both pointers start on `head`, so comparing before the first move would report a loop on every list.
- **Compare nodes, not values.** `slow == fast` asks "same node?"; two different nodes can hold the same value.
- **Empty list and one node:** `head = null` or a single node with `next = null` skip the loop and return `false`. A single node pointing to itself returns `true` on the first step.

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force: a set of visited nodes | O(n) | O(n): every node goes in the set |
| **Optimal: Floyd's slow and fast pointers** (my solution) | **O(n)**: `slow` takes at most n steps before they meet | **O(1)**: two pointers |

## Recognize it next time

- "Does following `next` (or any step function) ever repeat?": Linked List Cycle II (LeetCode 142, find where the loop starts), Happy Number (202), Find the Duplicate Number (287).
- The same slow/fast walk finds the middle of a list: when `fast` reaches the end, `slow` is halfway (Middle of the Linked List, 876; Palindrome Linked List, 234).

## My solution (optimal) · [`LinkedListCycle.java`](LinkedListCycle.java)

```java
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
```
