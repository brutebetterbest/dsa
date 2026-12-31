# 02 · Merge Two Sorted Lists

`Linked List` · `Easy` · [LeetCode #21](https://leetcode.com/problems/merge-two-sorted-lists/) · **Pattern: Dummy node + tail, take the smaller front node**

[![Merge Two Sorted Lists: the lesson, from brute force to optimal](https://img.youtube.com/vi/_3e7uTH-KCs/maxresdefault.jpg)](https://youtu.be/_3e7uTH-KCs)

▶ **[Watch the lesson](https://youtu.be/_3e7uTH-KCs)** · Quick version: **[Short](https://youtube.com/shorts/gRLtUUj6SYA)**

> **One-liner:** start with a `dummy` node and a `tail` on it. While both lists have nodes, hang the smaller front node on `tail`, move that list forward, and move `tail` forward. When one list runs out, hang the rest of the other one on `tail` in one step. Return `dummy.next`. O(m + n) time, O(1) space.

## Problem

Given the heads of two sorted linked lists, `list1` and `list2`, splice them into one sorted list and return its head. The result is made of the original nodes. `[1, 2, 4]` and `[1, 3, 4]` become `[1, 1, 2, 3, 4, 4]`. Each list has 0 to 50 nodes, with values from −100 to 100, sorted in non-decreasing order.

## From brute force to optimal

The lesson builds two solutions. The brute force is folded below; the optimal one, my solution, is the rest of this page. Below, `m` and `n` are the two lengths.

<details>
<summary><b>1. Brute force: pour every value into one list, sort it, rebuild</b> · O((m + n) log(m + n)) time · O(m + n) space</summary>

Ignore that the lists are already sorted: collect every value, sort them all, and build a new list from the sorted values. The sort costs O((m + n) log(m + n)), and the values and new nodes take O(m + n) space.

```java
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // pour every value into one list
        List<Integer> values = new ArrayList<>();
        for (ListNode node = list1; node != null; node = node.next) {
            values.add(node.val);
        }
        for (ListNode node = list2; node != null; node = node.next) {
            values.add(node.val);
        }
        Collections.sort(values);

        // build a new list from the sorted values
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }
}
```

</details>

**2. Optimal: take the smaller front node, again and again** · O(m + n) time · O(1) space, explained below.

## Optimal approach: the smallest node left is always at a front

Both lists are sorted, so the smallest node not yet placed is always one of the two front nodes. Compare them, take the smaller, and repeat:

1. **Start** with a `dummy` node (a placeholder, so the first node needs no special case) and `tail = dummy`.
2. **While both lists have nodes,** hang the smaller front node on `tail.next` (on a tie, take from `list1`), move that list forward, and move `tail` onto the node just placed.
3. **When one list runs out,** the rest of the other is already sorted, so `tail.next` takes all of it in one step.
4. **Return** `dummy.next`, the real head.

On `[1, 2, 4]` and `[1, 3, 4]`: 1 and 1 tie, so `list1`'s 1 goes first, then `list2`'s 1. Then 2 (beats 3), 3 (beats 4), and `list1`'s 4 on the tie. `list1` is empty, so `list2`'s last 4 is attached: `1 → 1 → 2 → 3 → 4 → 4`.

## Why it works

At every step, the merged part holds the smallest nodes so far, in order, and each list's front is its smallest remaining node. The smaller of the two fronts is therefore the smallest node left anywhere, so placing it next keeps the merged part sorted. Each step places one node, so it takes at most m + n steps, and only `next` arrows change: no new nodes.

## Watch out

- **Return `dummy.next`, not `dummy`.** The dummy's 0 isn't part of the answer.
- **Move `tail` after every placement,** or the next node overwrites the last one.
- **Attach the leftover, don't loop over it:** it's already sorted and linked.
- **Empty lists:** if either is empty, the loop never runs and the other list is the answer; both empty gives null.
- **`<=` keeps it stable:** on a tie, `list1`'s node goes first, so equal values keep their order.

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force: sort every value | O((m + n) log(m + n)) | O(m + n): the values and the new nodes |
| **Optimal: take the smaller front node** (my solution) | **O(m + n)**: each node is placed once | **O(1)**: `dummy` and `tail`; the nodes are reused |

## Recognize it next time

- "Merge sorted lists or arrays", "merge k sorted lists" (LeetCode 23), the merge step of merge sort, "add two numbers" (LeetCode 2): two fronts, take one, step forward, with a `dummy` node so the head needs no special case.
- A `dummy` node in front helps whenever the head of a result list might change or isn't known yet.

## My solution (optimal) · [`MergeTwoSortedLists.java`](MergeTwoSortedLists.java)

```java
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);    // placeholder in front of the merged list
        ListNode tail = dummy;               // last node of the merged list so far

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }

        // one list is used up: the rest of the other is already sorted
        if (list1 != null) {
            tail.next = list1;
        } else {
            tail.next = list2;
        }
        return dummy.next;
    }
}
```
