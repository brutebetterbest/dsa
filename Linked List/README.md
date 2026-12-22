# Linked List

Each problem folder has the approach, edge cases and my Java solution, with its lesson on YouTube.

| # | Problem | Difficulty | Pattern | One-liner |
|---|---|---|---|---|
| 01 | [Reverse Linked List](01-reverse-linked-list/) | Easy | Three pointers (prev, current, next) | Save `next = current.next`, flip `current.next = prev`, step `prev = current`, `current = next`; when `current` is null, `prev` is the new head |
