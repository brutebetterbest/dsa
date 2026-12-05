# 09 · String to Integer (atoi)

`Strings` · `Medium` · [LeetCode #8](https://leetcode.com/problems/string-to-integer-atoi/) · **Pattern: One pass, overflow checked before each step**

[![String to Integer (atoi): the lesson, from brute force to optimal](https://img.youtube.com/vi/y7xdUEWj6Bg/maxresdefault.jpg)](https://youtu.be/y7xdUEWj6Bg)

▶ **[Watch the lesson](https://youtu.be/y7xdUEWj6Bg)** · Quick version: **[Short](https://youtube.com/shorts/OqQA60yDh0I)**

> **One-liner:** skip the leading spaces, read one optional sign, then build the number digit by digit until the first non-digit. Before each `result = result * 10 + digit`, check `result > (Integer.MAX_VALUE − digit) / 10`: if it's true, the number won't fit in an `int`, so return `Integer.MAX_VALUE` (or `Integer.MIN_VALUE` for a `-`) right away.

## Problem

Implement `myAtoi(s)`, which turns the start of a string into a 32-bit signed integer, like C's `atoi`:

1. skip the leading spaces;
2. read one optional `-` or `+`;
3. read digits until the first non-digit or the end; leading zeros are fine, and no digits at all means `0`;
4. if the number is outside [−2³¹, 2³¹ − 1], clamp it to the nearer end.

`0 ≤ s.length ≤ 200`, and `s` holds English letters, digits, `' '`, `'+'`, `'-'` and `'.'`.

## From brute force to optimal

The lesson builds two solutions. Both read the string once, in O(n) time; the optimal one keeps no copy. The brute force is folded below; the optimal one, my solution, is the rest of this page.

<details>
<summary><b>1. Brute force: copy the digits, compare them with the limit as text</b> · O(n) time · O(n) space</summary>

Skip the spaces and read the sign as usual, skip the leading zeros, and copy the digits into a `StringBuilder`. Then decide as text: more digits than the limit, or as many but larger by `compareTo`, means the number doesn't fit, so clamp. Otherwise there are at most 10 digits, and they fit in a `long`.

```java
class Solution {
    public int myAtoi(String s) {
        int n = s.length();
        int i = 0;
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }
        boolean isNegative = false;
        if (i < n && (s.charAt(i) == '-' || s.charAt(i) == '+')) {
            isNegative = s.charAt(i) == '-';
            i++;
        }
        while (i < n && s.charAt(i) == '0') {    // leading zeros don't change the value
            i++;
        }

        StringBuilder digits = new StringBuilder();
        while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            digits.append(s.charAt(i));
            i++;
        }
        if (digits.length() == 0) {
            return 0;
        }

        // too big: more digits than the limit, or as many but larger
        String limit = isNegative ? "2147483648" : "2147483647";
        if (digits.length() > limit.length()
                || (digits.length() == limit.length() && digits.toString().compareTo(limit) > 0)) {
            return isNegative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        }
        long value = Long.parseLong(digits.toString());    // at most 10 digits: fits in a long
        return (int) (isNegative ? -value : value);
    }
}
```

</details>

**2. Optimal: build the number as you read, checking before each step** · O(n) time · O(1) space, explained below.

## Optimal approach: check before the number overflows

Reading `"42"`, a person builds the number as they go: 4, then 4 × 10 + 2 = 42. In code that's `result = result * 10 + digit`, with no copy. The danger is the step that goes past the largest `int`, 2,147,483,647: Java doesn't complain, the value silently wraps around to a negative number. So the check has to come **before** the step.

Work backwards from the limit: for `result * 10 + digit` to stay at most `Integer.MAX_VALUE`, `result` must be at most `(Integer.MAX_VALUE − digit) / 10` before the step. If it's bigger, the number can't fit, and every digit after this one only makes it bigger, so return the clamped answer at once.

1. **Skip the spaces.** If nothing is left, return `0`.
2. **Read one sign** into `isNegative`.
3. **Read the digits:** for each, check `result > (Integer.MAX_VALUE − digit) / 10` and clamp if so; otherwise `result = result * 10 + digit`. Stop at the first non-digit.
4. **Return** `-result` if the sign was `-`, else `result`.

On `"  -0042a7"`: the two spaces are skipped, the `-` sets `isNegative`, the digits 0, 0, 4, 2 build `result` = 42, and the `a` stops the reading, so the `7` is never read. The answer is −42.

On `"2147483650"`: after nine digits, `result` = 214,748,365 and the last digit is 0. `(2147483647 − 0) / 10` = 214,748,364, and 214,748,365 is bigger, so it returns 2,147,483,647 before the overflow can happen.

## Why it works

The check stops one step before `result` would pass `Integer.MAX_VALUE`, so `result` always holds the true value so far, never a wrapped one. The negative side needs no check of its own: every negative answer is `-result` with `result ≤ Integer.MAX_VALUE`, except −2,147,483,648, whose digits read as 2,147,483,648, one more than `Integer.MAX_VALUE`. The same check catches it and returns `Integer.MIN_VALUE`, which is exactly the right answer.

## Watch out

- **Check before, not after.** `int` wraps without an error (2,147,483,647 + 1 is −2,147,483,648), and a `long` overflows too after 19 digits; `s` can have 200. A `double` happens to hold 200 digits, but interviews expect a plain `int`.
- **One sign at most.** `"+-12"` and `"-+12"` are 0: after a sign, the next character must be a digit.
- **No digits means 0:** `"words and 987"`, `"-"`, `"   "`, `""`.
- **Stop at the first non-digit:** `"3.14"` is 3, `"1337c0d3"` is 1337.
- **Leading zeros are fine:** each one adds `0 × 10`, so `"00042"` is 42.
- **Only spaces, and only at the start,** are skipped: `" +0 123"` is 0.

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force: copy the digits, compare as text | O(n) | O(n): the copy of the digits |
| **Optimal: build as you read, check before each step** (my solution) | **O(n)**: each character is read at most once | **O(1)**: `i`, `isNegative`, `result` |

## Recognize it next time

- "Convert a string to a number", "reverse an integer" (LeetCode 7), "add or multiply numbers given as strings": build the number digit by digit, `result * 10 + digit`.
- Whenever it might not fit, check before the step, working backwards from the limit: `result > (MAX − digit) / 10`.

## My solution (optimal) · [`StringToIntegerAtoi.java`](StringToIntegerAtoi.java)

```java
class Solution {
    public int myAtoi(String s) {
        int n = s.length();
        int i = 0;

        // skip leading spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }
        if (i == n) {
            return 0;
        }

        // an optional sign
        boolean isNegative = false;
        if (s.charAt(i) == '-' || s.charAt(i) == '+') {
            isNegative = s.charAt(i) == '-';
            i++;
        }

        // digits, until the first non-digit
        int result = 0;
        while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            int digit = s.charAt(i) - '0';
            // result * 10 + digit would pass Integer.MAX_VALUE: clamp
            if (result > (Integer.MAX_VALUE - digit) / 10) {
                return isNegative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result = result * 10 + digit;
            i++;
        }
        return isNegative ? -result : result;
    }
}
```
