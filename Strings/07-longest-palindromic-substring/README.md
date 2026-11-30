# 07 · Longest Palindromic Substring

`Strings` · `Medium` · [LeetCode #5](https://leetcode.com/problems/longest-palindromic-substring/) · **Pattern: Manacher's algorithm (the mirror inside a palindrome)**

[![Longest Palindromic Substring: the lesson, from brute force to optimal](https://img.youtube.com/vi/ciC7nSEt4Ss/maxresdefault.jpg)](https://youtu.be/ciC7nSEt4Ss)

▶ **[Watch the lesson](https://youtu.be/ciC7nSEt4Ss)** · Quick version: **[Short](https://youtube.com/shorts/BDA5Tl1r9sA)**

> **One-liner:** inside a palindrome, the right half mirrors the left half. Walking the centers left to right, a center inside the rightmost palindrome so far starts with its mirror's answer, `radius[mirror]`, capped at that palindrome's edge `right`, and only compares letters past what's known. `right` only moves right, so it's O(n).

## Problem

Given a string `s`, return its longest palindromic substring: the longest run of characters next to each other that reads the same backwards. `1 ≤ s.length ≤ 1000`, and `s` holds only digits and English letters.

## From brute force to optimal

The lesson builds three solutions in order. The earlier ones are folded below; the optimal one, my solution, is the rest of this page.

<details>
<summary><b>1. Brute force: check every substring</b> · O(n³) time · O(1) space</summary>

Try every substring `s[left..right]`, check it with two pointers from both ends, and keep the longest palindrome.

```java
class Solution {
    public String longestPalindrome(String s) {
        int start = 0;
        int maxLength = 1;
        for (int left = 0; left < s.length(); left++) {
            for (int right = left; right < s.length(); right++) {
                int length = right - left + 1;
                if (length > maxLength && isPalindrome(s, left, right)) {
                    start = left;
                    maxLength = length;
                }
            }
        }
        return s.substring(start, start + maxLength);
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
<summary><b>2. Better: expand around every center</b> · O(n²) time · O(1) space</summary>

A palindrome is built outwards from its middle, so instead of checking substrings, grow one from every center: each letter (odd lengths) and each gap between two letters (even lengths), until the two ends differ. This was my first solution, in [`LongestPalindromicSubstringExpandAroundCenter.java`](LongestPalindromicSubstringExpandAroundCenter.java), and it's what interviews usually expect.

```java
class Solution {
    public String longestPalindrome(String s) {
        int start = 0;
        int maxLength = 1;

        for (int i = 0; i < s.length(); i++) {
            int oddLength = expandAroundCenter(s, i, i);       // centered on s[i]
            int evenLength = expandAroundCenter(s, i, i + 1);  // centered between s[i] and s[i + 1]
            int length = Math.max(oddLength, evenLength);
            if (length > maxLength) {
                maxLength = length;
                start = i - (length - 1) / 2;
            }
        }
        return s.substring(start, start + maxLength);
    }

    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;    // the loop stops one step past each end
    }
}
```

</details>

**3. Optimal: Manacher's algorithm** · O(n) time · O(n) space, explained below.

## Optimal approach: reuse the mirror inside the rightmost palindrome

Expanding around every center compares the same letters again and again: on `"aaaa…"`, every center grows all the way to an end. Manacher's algorithm notices that inside a palindrome the right half is the left half reversed, so a center there already knows most of its answer from its mirror on the left.

1. **Pad the string:** `"abc"` becomes `$#a#b#c#^`. Every palindrome now has odd length and one center, even ones like `"abba"` too. `radius[i]`, how far the palindrome centered at `i` reaches on each side in `padded`, equals its length in `s`. The two end markers stop every expansion.
2. **Start from the mirror:** `center` and `right` describe the palindrome that reaches furthest right so far. If `i < right`, `i` sits inside it, and `mirror = 2·center − i` is its reflection. So `radius[i]` starts at `radius[mirror]`, but no further than `right − i`: past the edge, the mirror tells us nothing.
3. **Expand:** compare letters past the known radius, exactly as in expand around center.
4. **Move the edge:** if the palindrome at `i` reaches past `right`, it becomes the new `center` and `right`.
5. **Keep the best:** the largest `radius` and its center. In `s`, that palindrome starts at `(bestCenter − maxLength) / 2`.

On `"abcbcbabc"`, the `b` at index 3 grows to `"abcbcba"`, the rightmost palindrome so far. The next letter, the `c` at index 4, mirrors the `c` at index 2, whose palindrome `"bcb"` lies fully inside, so it gets the same `"bcb"` around itself (indexes 3–5) for free: one check past it fails, and nothing else is compared. The `a` at index 6 mirrors the `a` at index 0, which touches the big palindrome's left edge, so it only knows `"a"`. It expands past the edge and finds `"cbabc"`. The answer is `"abcbcba"`.

## Why it works

Inside the rightmost palindrome, every letter equals its reflection, so the palindrome around `mirror` is reflected around `i`, as far as it stays inside. Past `right` nothing is known, which is why the copied radius is capped at `right − i` and then expanded. A copy that stays inside can't grow, so every successful comparison pushes `right` one step further, and `right` never moves back: all the expanding adds up to at most the length of `padded`, O(n) in total.

## Watch out

- **Cap the mirror's radius at `right − i`.** The mirror's palindrome can reach past the big palindrome's left edge, and that part isn't reflected. Without the cap, `"ababbb"` returns `"babbb"`, which isn't a palindrome.
- **Even palindromes need the padding.** Without the `#`s, `"abba"` has no middle letter to stand on; with them, it's centered on the `#` between the two `b`s.
- **The end markers must differ from each other and never appear in `s`.** `$` on the left and `^` on the right stop the `while` loop at the ends without bounds checks; `s` holds only letters and digits, so they're safe.
- **Map back with `(bestCenter − maxLength) / 2`.** A padded palindrome always starts on a `#` at an odd index, so integer division lands on its first real letter.
- **A single letter is a palindrome,** so a string with no repeats returns its first letter.

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force: check every substring | O(n³) | O(1) |
| Better: expand around every center | O(n²): on `"aaaa…"` every center grows to an end | O(1) |
| **Optimal: Manacher's algorithm** (my solution) | **O(n)**: `right` only moves right, so all the expanding adds up to at most the length of `padded` | **O(n)**: `padded` and `radius` |

## Recognize it next time

- "Longest palindromic substring" or "count palindromic substrings": expand around every center is the go-to at O(n²). Manacher's gives O(n) for both; the count is the sum of `(radius[i] + 1) / 2`.
- In an interview, expand around center is usually enough. Manacher's is the O(n) follow-up: keep the rightmost palindrome, and let every center inside it start from its mirror.

## My solution (optimal) · [`LongestPalindromicSubstring.java`](LongestPalindromicSubstring.java)

```java
class Solution {
    public String longestPalindrome(String s) {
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
        int maxLength = 0;
        int bestCenter = 0;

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
            if (radius[i] > maxLength) {
                maxLength = radius[i];
                bestCenter = i;
            }
        }
        int start = (bestCenter - maxLength) / 2;
        return s.substring(start, start + maxLength);
    }
}
```
