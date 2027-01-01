# 04 · Middle of the Linked List

`Linked List` · `Easy` · [LeetCode #876](https://leetcode.com/problems/middle-of-the-linked-list/) · **Pattern: Slow and fast pointers**

[![Middle of the Linked List: the lesson, from brute force to optimal](https://img.youtube.com/vi/-mgH0z0tKZk/maxresdefault.jpg)](https://youtu.be/-mgH0z0tKZk)

▶ **[Watch the lesson](https://youtu.be/-mgH0z0tKZk)** · Quick version: **[Short](https://youtube.com/shorts/nrZwLSHT5GY)**

> **One-liner:** start `slow` and `fast` at the head. Each step, `slow` moves one node and `fast` moves two. When `fast` runs out of room (`fast` or `fast.next` is null), `slow` has covered half the list: it's on the middle, the second middle on an even length. O(n) time, O(1) space, one pass.

## Problem

Given `head`, the head of a singly linked list, return the middle node. If there are two middle nodes, return the second one. `1 → 2 → 3 → 4 → 5` returns the node 3; `1 → 2 → 3 → 4 → 5 → 6` has two middles, 3 and 4, and returns the node 4. The list has 1 to 100 nodes.

## From brute force to optimal

The lesson builds two solutions. The brute force is folded below; the optimal one, my solution, is the rest of this page.

<details>
<summary><b>1. Brute force: copy the nodes into a list, index the middle</b> · O(n) time · O(n) space</summary>

A linked list can't jump to an index, so copy every node into an `ArrayList`, which can. With `n` nodes, the middle is at index `n / 2`: index 2 of 5 nodes (the 3), and index 3 of 6 nodes (the 4, the second middle). The list costs O(n) extra space.

```java
class Solution {
    public ListNode middleNode(ListNode head) {
        List<ListNode> nodes = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) {
            nodes.add(node);
        }
        return nodes.get(nodes.size() / 2);     // second middle on an even length
    }
}
```

</details>

**2. Optimal: slow and fast pointers, one pass** · O(n) time · O(1) space, explained below.

## What if you count the nodes first?

Counting first drops the extra list: walk once to count `n`, then walk again `n / 2` steps from the head. That's also O(n) time and O(1) space, but it walks the list one and a half times and needs `n` before it can start. The slow and fast pointers find the middle in a single walk, without ever knowing `n`.

<details>
<summary>Count, then walk · O(n) time · O(1) space · two passes</summary>

```java
class Solution {
    public ListNode middleNode(ListNode head) {
        int count = 0;
        for (ListNode node = head; node != null; node = node.next) {
            count++;
        }
        ListNode middle = head;
        for (int step = 0; step < count / 2; step++) {
            middle = middle.next;
        }
        return middle;
    }
}
```

</details>

## Optimal approach: fast covers the list while slow covers half

Two runners start together, one twice as fast as the other. When the fast one reaches the finish, the slow one is exactly halfway. So:

1. **Start** `slow` and `fast` at `head`.
2. **While `fast` and `fast.next` both exist,** `slow` moves one node and `fast` moves two.
3. **When the loop stops,** `slow` is on the middle.

On `1 → 2 → 3 → 4 → 5`: after step 1, `slow` is on 2 and `fast` on 3; after step 2, `slow` is on 3 and `fast` on 5. `fast.next` is null, so the loop stops: the answer is 3.

On `1 → 2 → 3 → 4 → 5 → 6`: the same two steps put `slow` on 3 and `fast` on 5. This time `fast.next` is 6, so there's one more step: `slow` moves to 4 and `fast` jumps past 6 onto null. The answer is 4, the second middle.

## Why it works

After `k` steps, `fast` has moved `2k` nodes and `slow` has moved `k`. The loop stops when `fast` can't take two more hops, which is when `2k` reaches the end: `k = n / 2` steps (rounded down). So `slow` ends at index `n / 2`, the same node the brute force picks, with no list and no count.

## What if the question wants the first middle?

On an even length, stop one step earlier: loop only while `fast` has a node **two** ahead.

```java
class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;            // even length: the first of the two middles
    }
}
```

On `1 → 2 → 3 → 4 → 5 → 6`, after two steps `fast` is on 5: `fast.next` is 6 but `fast.next.next` is null, so the loop stops with `slow` on 3, the first middle. Odd lengths still give the one middle (3 on `1 → 2 → 3 → 4 → 5`). It reads `fast.next` straight away, so it needs at least one node, which this problem guarantees. Splitting a list for merge sort (LeetCode 148) uses this version.

## Watch out

- **Check `fast != null` before `fast.next`.** On an even length, `fast` itself lands on null; reading `fast.next` then would throw.
- **The loop condition decides which middle you get:** `fast != null && fast.next != null` gives the second, `fast.next != null && fast.next.next != null` gives the first.
- **One node:** the loop never runs and `head` is the middle. **Two nodes:** the second middle is the 2.

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force: copy the nodes into a list | O(n) | O(n): the list of nodes |
| Count, then walk | O(n), two passes | O(1) |
| **Optimal: slow and fast pointers** (my solution) | **O(n)**, one pass: `fast` reaches the end in about n/2 steps | **O(1)**: two pointers |

## Recognize it next time

- "Find the middle", "split the list in half": Palindrome Linked List (LeetCode 234), Reorder List (143) and Sort List (148) all start by finding the middle this way.
- It's the same walk as Floyd's cycle detection in Linked List Cycle (141): there `fast` laps `slow` on a loop; here `fast` reaches the end while `slow` is halfway.

## My solution (optimal) · [`MiddleOfTheLinkedList.java`](MiddleOfTheLinkedList.java)

```java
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
```
