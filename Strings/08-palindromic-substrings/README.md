# 08 · Palindromic Substrings

`Strings` · `Medium` · [LeetCode #647](https://leetcode.com/problems/palindromic-substrings/) · **Pattern: Manacher's algorithm, counting from the radii**

[![Palindromic Substrings: the lesson, from brute force to optimal](https://img.youtube.com/vi/hONaKwpxvVg/maxresdefault.jpg)](https://youtu.be/hONaKwpxvVg)

▶ **[Watch the lesson](https://youtu.be/hONaKwpxvVg)** · Quick version: **[Short](https://youtube.com/shorts/mrTyBD_IAVM)**

> **One-liner:** every palindrome has a center, and the longest one on a center holds all the shorter ones on it: trim a letter off each end and it's still a palindrome. Manacher's algorithm finds the longest one on every center in O(n), as `radius[i]`, and a radius `r` holds `(r + 1) / 2` palindromes. The answer is their sum.

## Problem

Given a string `s`, return how many of its substrings are palindromes. A substring is a run of characters next to each other, and the same letters at different positions count separately: `"aaa"` has 6 (three `"a"`, two `"aa"`, one `"aaa"`). `1 ≤ s.length ≤ 1000`, and `s` holds only lowercase English letters.

## From brute force to optimal

The lesson builds three solutions in order. The earlier ones are folded below; the optimal one, my solution, is the rest of this page.

<details>
<summary><b>1. Brute force: check every substring</b> · O(n³) time · O(1) space</summary>

Try every substring `s[left..right]`, check it with two pointers from both ends, and count the palindromes.

```java
class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for (int left = 0; left < s.length(); left++) {
            for (int right = left; right < s.length(); right++) {
                if (isPalindrome(s, left, right)) {
                    count++;
                }
            }
        }
        return count;
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
```

</details>

<details>
<summary><b>2. Better: count around every center</b> · O(n²) time · O(1) space</summary>

A palindrome grows outwards from its middle, and every step out that still matches is one more palindrome on that center. So grow from every center, each letter (odd lengths) and each gap between two letters (even lengths), and count each step until the two ends differ. This was my first solution, in [`PalindromicSubstringsExpandAroundCenter.java`](PalindromicSubstringsExpandAroundCenter.java), and it's what interviews usually expect.

```java
class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += countAroundCenter(s, i, i);        // odd lengths, centered on s[i]
            count += countAroundCenter(s, i, i + 1);    // even lengths, centered between s[i] and s[i + 1]
        }
        return count;
    }

    private int countAroundCenter(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;    // s[left..right] is one more palindrome on this center
            left--;
            right++;
        }
        return count;
    }
}
```

</details>

**3. Optimal: Manacher's algorithm** · O(n) time · O(n) space, explained below.

## Optimal approach: the longest palindrome on each center, from Manacher's

Counting around every center grows each palindrome one step at a time, and on `"aaaa…"` every center grows all the way to an end. But the count on a center only needs the longest palindrome there: if `"abaaba"` is a palindrome, so are `"baab"` and `"aa"`, the same center with a letter trimmed off each end. And the longest palindrome on every center is exactly what Manacher's algorithm finds, in O(n) (see [07 · Longest Palindromic Substring](../07-longest-palindromic-substring/)).

1. **Pad the string:** `"abc"` becomes `$#a#b#c#^`. Every palindrome now has a single center cell, even ones on a `#`. `radius[i]`, how far the palindrome centered at `i` reaches on each side in `padded`, equals its length in `s`.
2. **Walk the cells with Manacher's:** a cell inside the rightmost palindrome (`center`, `right`) starts from its mirror's radius, `radius[2·center − i]`, capped at `right − i`, then expands; if it reaches past `right`, it becomes the new `center` and `right`.
3. **Count from the radii:** a palindrome of length `r` holds the ones of length `r`, `r − 2`, `r − 4`, … on its center, down to 1 or 2 letters. That's `(r + 1) / 2` of them, for a letter's odd `r` and a `#`'s even `r` alike. Add them up.

On `"abaabab"`, the gap between the two a's (indexes 2 and 3) has radius 6, `"abaaba"`, so it holds 3 palindromes: `"abaaba"`, `"baab"` and `"aa"`. The b at index 4 mirrors the b at index 1 across that gap; its `"aba"` lies fully inside, so it gets radius 3 for free, 2 palindromes, `"aba"` and `"b"`. The last b mirrors the b at index 4, whose `"aba"` sticks out past the left edge of the rightmost palindrome (`"bab"`, indexes 4 to 6), so it's capped at radius 1. The radii on the letters are 1, 3, 1, 1, 3, 3, 1, and on the gaps 0 except that 6: 1 + 2 + 1 + 1 + 2 + 2 + 1 + 3 = **13**.

## Why it works

Every palindromic substring has exactly one center, a letter or a gap, and on that center it's one of the nested palindromes inside the longest one: trimming one letter off each end of a palindrome leaves a palindrome. So the palindromes on a center are the longest one and each trim of it, `(radius + 1) / 2` in all, and every substring is counted once, on its own center. Manacher's algorithm gets every `radius` in O(n), because `right` only moves right.

## Watch out

- **Add `(r + 1) / 2`, not `r`.** A radius is a length in letters; the palindromes on a center go down two letters at a time.
- **The `#` centers count too.** They hold the even palindromes, like `"aa"` and `"baab"`; skipping them misses every one of those. Their radius is always even, so `(r + 1) / 2` is `r / 2` there.
- **Cap the mirror's radius at `right − i`.** As in Longest Palindromic Substring: past `right` the mirror tells us nothing.
- **The end markers have radius 0,** so summing the whole `radius` array adds nothing extra.
- **The count fits in an `int`:** at most `n(n + 1) / 2` = 500,500 for `n` = 1000.

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force: check every substring | O(n³) | O(1) |
| Better: count around every center | O(n²): on `"aaaa…"` every center grows to an end | O(1) |
| **Optimal: Manacher's algorithm** (my solution) | **O(n)**: `right` only moves right, and the sum is one pass over `radius` | **O(n)**: `padded` and `radius` |

## Recognize it next time

- "Count the palindromic substrings" or "the longest palindromic substring": both come from the longest palindrome on every center. Count around every center at O(n²) is what interviews usually expect; Manacher's gives every radius in O(n).
- From the radii: the longest palindrome is the largest radius ([07](../07-longest-palindromic-substring/)); the count is the sum of `(radius + 1) / 2` (this problem).

## My solution (optimal) · [`PalindromicSubstrings.java`](PalindromicSubstrings.java)

```java
class Solution {
    public int countSubstrings(String s) {
        // "abc" → $#a#b#c#^ : every palindrome gets a single center, and the two different
        // end markers stop the expansion without bounds checks
        char[] padded = new char[2 * s.length() + 3];
        padded[0] = '$';
        for (int i = 0; i < s.length(); i++) {
            padded[2 * i + 1] = '#';
            padded[2 * i + 2] = s.charAt(i);
        }
        padded[padded.length - 2] = '#';
        padded[padded.length - 1] = '^';

        int[] radius = new int[padded.length];    // radius[i] = the length in s of the palindrome centered at i
        int center = 0;
        int right = 0;
        for (int i = 1; i < padded.length - 1; i++) {
            int mirror = 2 * center - i;
            if (i < right) {
                radius[i] = Math.min(right - i, radius[mirror]);
            }
            while (padded[i - radius[i] - 1] == padded[i + radius[i] + 1]) {
                radius[i]++;
            }
            if (i + radius[i] > right) {
                center = i;
                right = i + radius[i];
            }
        }

        int count = 0;
        for (int r : radius) {
            count += (r + 1) / 2;    // a palindrome of length r holds (r + 1) / 2 palindromes on its center
        }
        return count;
    }
}
```
