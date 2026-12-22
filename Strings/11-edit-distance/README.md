# 11 · Edit Distance

`Strings` · `Medium` · [LeetCode #72](https://leetcode.com/problems/edit-distance/) · **Pattern: 2D dynamic programming, kept to one row**

[![Edit Distance: the lesson, from brute force to optimal](https://img.youtube.com/vi/WUlTozP5CcE/maxresdefault.jpg)](https://youtu.be/WUlTozP5CcE)

▶ **[Watch the lesson](https://youtu.be/WUlTozP5CcE)** · Quick version: **[Short](https://youtube.com/shorts/6i5KVgtDWyg)**

> **One-liner:** `dp[i][j]` is the fewest operations to turn the first `i` letters of `word1` into the first `j` of `word2`. If the last letters match, it's the diagonal `dp[i - 1][j - 1]` for free; if not, it's 1 + the smallest of delete (`up`), insert (`left`) and replace (`diagonal`). Each row only reads the row above, so one row of the shorter word's length is enough: O(m·n) time, O(min(m, n)) space.

## Problem

Given two words, return the fewest operations that turn `word1` into `word2`, where one operation inserts a letter, deletes a letter or replaces a letter. `0 ≤ word1.length, word2.length ≤ 500`, and both hold lowercase English letters. This count is also called the Levenshtein distance, and spell checkers use it to find the closest word.

## From brute force to optimal

The lesson builds three solutions in order. The earlier ones are folded below; the optimal one, my solution, is the rest of this page. Below, `m` and `n` are the two lengths.

<details>
<summary><b>1. Brute force: try all three operations</b> · O(3^(m+n)) time · O(m + n) space</summary>

Look at the last letters. If they match, they need nothing: drop both. If they don't, one operation fixes the end of the word, so try all three (delete word1's letter, insert word2's letter, or replace one with the other), solve what's left, and keep the cheapest. Each mismatch branches three ways, up to m + n levels deep.

```java
class Solution {
    public int minDistance(String word1, String word2) {
        return minOps(word1, word2, word1.length(), word2.length());
    }

    // fewest operations to turn the first i letters of word1 into the first j of word2
    private int minOps(String word1, String word2, int i, int j) {
        if (i == 0) {
            return j;    // insert all j letters
        }
        if (j == 0) {
            return i;    // delete all i letters
        }
        if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
            return minOps(word1, word2, i - 1, j - 1);    // same last letter: nothing to do
        }
        int delete = 1 + minOps(word1, word2, i - 1, j);
        int insert = 1 + minOps(word1, word2, i, j - 1);
        int replace = 1 + minOps(word1, word2, i - 1, j - 1);
        return Math.min(delete, Math.min(insert, replace));
    }
}
```

</details>

<details>
<summary><b>2. Better: a grid of answers, filled row by row</b> · O(m·n) time · O(m·n) space</summary>

The recursion asks the same questions again and again: "first `i` letters into first `j` letters" comes up along many paths. There are only (m + 1)(n + 1) different questions, so answer each one once, in a grid, starting from the smallest. Row 0 and column 0 are the easy ones (insert `j` letters, delete `i` letters), and every other cell needs only the three cells above and to its left. This was my second solution, in [`EditDistanceTable.java`](EditDistanceTable.java); my first cached the recursion's answers top-down (a memo), which fills the same grid.

```java
class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        // dp[i][j] = fewest operations to turn the first i letters of word1 into the first j of word2
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;    // delete all i letters
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;    // insert all j letters
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];    // same letter: nothing to do
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j], Math.min(dp[i][j - 1], dp[i - 1][j - 1]));    // delete, insert, replace
                }
            }
        }
        return dp[m][n];
    }
}
```

</details>

**3. Optimal: one row instead of the grid** · O(m·n) time · O(min(m, n)) space, explained below.

## Optimal approach: each row only needs the row above

Filling the grid, a cell reads three neighbours: `up` (the row above), `diagonal` (the row above, one column left) and `left` (this row). Nothing reads two rows back. So keep a single row `dp` and overwrite it in place, left to right:

1. **Keep the row short:** the distance is the same both ways (an insert one way is a delete the other), so swap the words if needed and make the row the shorter word's length + 1. Start it at `0, 1, 2, …, n`: from nothing, insert `j` letters.
2. **For each letter of `word1`,** save `diagonal = dp[0]`, then set `dp[0] = i` (delete all `i` letters).
3. **For each cell `j`:** `up = dp[j]` still holds the row above. If the letters match, `dp[j] = diagonal`; if not, `dp[j] = 1 + min(diagonal, up, dp[j - 1])`, where `dp[j - 1]` is already this row's `left`. Then the old `up` becomes the next cell's `diagonal`.
4. **Return** `dp[n]`.

On `word1 = "horse"`, `word2 = "ros"`, the rows go:

| | "" | r | o | s |
|---|---|---|---|---|
| "" | 0 | 1 | 2 | 3 |
| h | 1 | 1 | 2 | 3 |
| o | 2 | 2 | 1 | 2 |
| r | 3 | 2 | 2 | 2 |
| s | 4 | 3 | 3 | 2 |
| e | 5 | 4 | 4 | 3 |

The o's match, so "ho" → "ro" costs the diagonal's 1 (replace h). The answer is the last cell, **3**: replace h with r (`rorse`), delete r (`rose`), delete e (`ros`). The one-row version holds just one line of this table at a time.

## Why it works

Every way to edit `word1` into `word2` has to deal with the last letters. If they're equal, matching them is never worse than anything else. If not, one of exactly three moves takes care of the end: delete `word1`'s last letter, insert `word2`'s last letter, or replace one with the other. Each leaves a smaller question of the same shape, so the cheapest of the three, plus 1, is the answer. Filling the cells smallest first means every neighbour is ready when it's read.

## Watch out

- **Save `up` before you overwrite `dp[j]`.** It becomes the next cell's `diagonal`; once `dp[j]` changes, the row above is gone.
- **Row 0 and column 0 aren't 0.** Turning `"abc"` into `""` takes 3 deletes, and `""` into `"ros"` takes 3 inserts.
- **An empty word:** the answer is the other word's length; the loops handle it with no special case.
- **Indexes are lengths:** `dp[i][j]` is about the first `i` letters, so the letters compared are `word1.charAt(i - 1)` and `word2.charAt(j - 1)`.
- **A match costs nothing, so don't add 1:** `dp[i][j] = dp[i - 1][j - 1]`.

## Complexity

| Approach | Time | Space |
|---|---|---|
| Brute force: try all three operations | O(3^(m+n)) | O(m + n): the recursion |
| Better: a grid filled row by row | O(m·n) | O(m·n): the grid |
| **Optimal: one row** (my solution) | **O(m·n)**: every cell is filled once | **O(min(m, n))**: one row of the shorter word |

## Recognize it next time

- "Fewest operations to turn one string into another", "longest common subsequence", "is one string an interleaving of two others": a 2D grid where `dp[i][j]` answers the question for the first `i` and first `j` letters.
- When a cell only reads the row above (and its left neighbour), keep one row; save the value you're about to overwrite if the next cell needs it as its diagonal.

## My solution (optimal) · [`EditDistance.java`](EditDistance.java)

```java
class Solution {
    public int minDistance(String word1, String word2) {
        // the distance is the same both ways, so keep the row as short as possible
        if (word2.length() > word1.length()) {
            String swap = word1;
            word1 = word2;
            word2 = swap;
        }
        int n = word2.length();

        // dp[j] = fewest operations to turn the first i letters of word1 into the first j of word2
        int[] dp = new int[n + 1];
        for (int j = 0; j <= n; j++) {
            dp[j] = j;    // i = 0: insert all j letters
        }

        for (int i = 1; i <= word1.length(); i++) {
            int diagonal = dp[0];    // the row above, one column left
            dp[0] = i;               // j = 0: delete all i letters
            for (int j = 1; j <= n; j++) {
                int up = dp[j];      // the row above, same column
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[j] = diagonal;    // same letter: nothing to do
                } else {
                    dp[j] = 1 + Math.min(diagonal, Math.min(up, dp[j - 1]));    // replace, delete, insert
                }
                diagonal = up;
            }
        }
        return dp[n];
    }
}
```
