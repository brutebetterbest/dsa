# Linked List

Each problem folder has the approach, edge cases and my Java solution, with its lesson on YouTube.

| # | Problem | Difficulty | Pattern | One-liner |
|---|---|---|---|---|
| 01 | [Reverse Linked List](01-reverse-linked-list/) | Easy | Three pointers (prev, current, next) | Save `next = current.next`, flip `current.next = prev`, step `prev = current`, `current = next`; when `current` is null, `prev` is the new head |
| 02 | [Merge Two Sorted Lists](02-merge-two-sorted-lists/) | Easy | Dummy node + tail, take the smaller front node | `dummy` placeholder, `tail` on it; while both lists have nodes, hang the smaller front (`<=` takes `list1`) on `tail` and step; attach the leftover; return `dummy.next` |
| 03 | [Linked List Cycle](03-linked-list-cycle/) | Easy | Floyd's cycle detection (slow and fast pointers) | `slow` moves 1, `fast` moves 2; `fast` hits null → no loop; `slow == fast` → `fast` lapped `slow`, so the list loops |
| 04 | [Middle of the Linked List](04-middle-of-the-linked-list/) | Easy | Slow and fast pointers | `slow` moves 1, `fast` moves 2; when `fast` or `fast.next` is null, `slow` is on the middle (the second middle on an even length) |
| 05 | [Remove Nth Node From End of List](05-remove-nth-node-from-end-of-list/) | Medium | Two pointers with an n-node gap + dummy node | `dummy` before `head`; `ahead` moves `n` nodes first, then both move until `ahead` is on the last node; `behind` is just before the target: `behind.next = behind.next.next`; return `dummy.next` |
