# 10 · Minimum Window Substring

`Strings` · `Hard` · [LeetCode #76](https://leetcode.com/problems/minimum-window-substring/) · **Pattern: Sliding window with a need count**

[![Minimum Window Substring: the lesson, from brute force to optimal](https://img.youtube.com/vi/p2vkH_z5chk/maxresdefault.jpg)](https://youtu.be/p2vkH_z5chk)

▶ **[Watch the lesson](https://youtu.be/p2vkH_z5chk)** · Quick version: **[Short](https://youtube.com/shorts/TkFXVErPBew)**

> **One-liner:** `need[c]` counts how many more of each letter the window still needs, and `matched` how many of t's letters it covers. Grow the window with `right` until `matched == t.length()`, then record it and shrink from `left` while it still covers t. Both ends only move forward, so it's O(m + n).

## Problem

Given strings `s` and `t`, return the shortest substring of `s` that contains every character of `t`, duplicates included (`t = "AAB"` needs two A's and a B). If there's none, return `""`. The answer is unique. `1 ≤ s.length, t.length ≤ 10⁵`, and both hold upper- and lowercase English letters, which are different characters. Follow-up: can it run in O(m + n) time?

## From brute force to optimal

The lesson builds three solutions in order. The earlier ones are folded below; the optimal one, my solution, is the rest of this page. Below, `n` is the length of `s` and `m` the length of `t`.

<details>
<summary><b>1. Brute force: check every window</b> · O(n³) time · O(1) space</summary>

Try every window `s[left..right]`, count its letters against `t`, and keep the shortest one that covers it. There are about n²/2 windows, and each check reads up to n letters. (No window can cover a longer `t`, so `m ≤ n` whenever there's an answer.)

```java
class Solution {
    public String minWindow(String s, String t) {
        int bestStart = 0;
        int minLength = Integer.MAX_VALUE;
        for (int left = 0; left < s.length(); left++) {
            for (int right = left; right < s.length(); right++) {
                if (right - left + 1 < minLength && covers(s, left, right, t)) {
                    bestStart = left;
                    minLength = right - left + 1;
                }
            }
        }
        return minLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + minLength);
    }

    // does s[left..right] hold every letter of t, as many times as t does?
    private boolean covers(String s, int left, int right, String t) {
        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }
        for (int i = left; i <= right; i++) {
            need[s.charAt(i)]--;
        }
        for (int count : need) {
            if (count > 0) {
                return false;
            }
        }
        return true;
    }
}
```

</details>

<details>
<summary><b>2. Better: from each start, grow until t is covered</b> · O(n²) time · O(1) space</summary>

Fix each start `left` and grow `right`, updating the counts one letter at a time instead of recounting. The first `right` that covers t gives the shortest window from that start, so stop there. That's up to n steps for each of n starts.

```java
class Solution {
    public String minWindow(String s, String t) {
        int bestStart = 0;
        int minLength = Integer.MAX_VALUE;
        for (int left = 0; left < s.length(); left++) {
            int[] need = new int[128];
            for (char c : t.toCharArray()) {
                need[c]++;
            }
            int matched = 0;
            for (int right = left; right < s.length(); right++) {
                char c = s.charAt(right);
                if (need[c] > 0) {
                    matched++;
                }
                need[c]--;
                if (matched == t.length()) {    // the shortest window from this start
                    if (right - left + 1 < minLength) {
                        bestStart = left;
                        minLength = right - left + 1;
                    }
                    break;
                }
            }
        }
        return minLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + minLength);
    }
}
```

</details>

**3. Optimal: a sliding window** · O(m + n) time · O(1) space, explained below.

## Optimal approach: grow until it covers t, then shrink while it still does

Growing from every start throws away what it just learned. If the shortest window from `left` ends at `right`, the shortest window from `left + 1` can't end before `right`: a smaller one would also cover t from `left`. So the end never needs to move back, and neither does the start. One window slides across `s`, each end only moving forward.

1. **Count what's needed:** `need[c]++` for every letter of `t`. A letter not in `t` stays at 0.
2. **Grow with `right`:** if `need[c] > 0`, this letter is still missing, so `matched++`. Then `need[c]--` either way; below 0 means the window has more than enough.
3. **When `matched == t.length()`,** the window covers t: record it if it's the shortest so far, then remove `s[left]`. If its `need` was exactly 0, the window is now one short, so `matched--`. Then `need[out]++` and `left++`, and repeat while it still covers t.
4. **Return** the best window, or `""` if no window ever covered t.

On `s = "ADOBECODEBANC"`, `t = "ABC"`: the window first covers t at `"ADOBEC"` (0 to 5, 6 letters). Removing the A leaves it one short, so `right` grows until the next A at index 10. `"DOBECODEBA"` covers t again and shrinks letter by letter to `"CODEBA"`, then loses its C. Growing to the last C at index 12 gives `"ODEBANC"`, which shrinks to `"EBANC"` and then `"BANC"`, 4 letters, the answer.

## Why it works

Every window that covers t gets shrunk until it stops covering t, so for each `right` the loop finds the shortest covering window ending there, and keeps the shortest of those. `matched` counts only useful letters: it goes up while `need[c] > 0`, so a third A when t needs two doesn't count, and it goes down only when a letter's `need` was exactly 0. `left` and `right` each move at most n times, plus m steps to count `t`.

## Watch out

- **Count only letters that were still needed.** `matched++` only when `need[c] > 0` before the decrement. Counting every A would let `"AAA"` look like it covers `"AAB"`.
- **Record before you remove.** Inside the `while`, the window still covers t when it's measured; after `left++` it may not.
- **Letters not in `t` need no special case.** Their `need` starts at 0 and only goes negative while they're in the window, so they never pass `need[c] > 0` and never touch `matched`.
- **Case matters:** `'a'` and `'A'` are different characters, which is why `need` has 128 slots.
- **No answer:** if `t` has a letter that `s` lacks, or more copies of one, `minLength` stays at `Integer.MAX_VALUE` and the result is `""`.

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force: check every window | O(n³) | O(1): one count array of 128 |
| Better: from each start, grow until t is covered | O(n²) | O(1) |
| **Optimal: sliding window** (my solution) | **O(m + n)**: each end moves at most n times | **O(1)**: `need` has a fixed 128 slots |

## Recognize it next time

- "Shortest (or longest) substring that contains / satisfies …": a sliding window. Grow with `right`; shrink with `left` while the window is still valid (shortest) or until it's valid again (longest, like [04](../04-longest-substring-without-repeating-characters/) and [06](../06-longest-repeating-character-replacement/)).
- For "contains all of t", keep `need` counts and one `matched` number, so checking the window is O(1).

## My solution (optimal) · [`MinimumWindowSubstring.java`](MinimumWindowSubstring.java)

```java
class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }

        // need[c] = how many more c's the window still needs (below 0: more than enough)
        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int matched = 0;    // letters of t the window covers
        int bestStart = 0;
        int minLength = Integer.MAX_VALUE;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (need[c] > 0) {
                matched++;
            }
            need[c]--;

            // the window covers all of t: record it, then shrink from the left while it still does
            while (matched == t.length()) {
                if (right - left + 1 < minLength) {
                    bestStart = left;
                    minLength = right - left + 1;
                }
                char out = s.charAt(left);
                if (need[out] == 0) {    // exactly enough of it: without it, one short
                    matched--;
                }
                need[out]++;
                left++;
            }
        }
        return minLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + minLength);
    }
}
```
