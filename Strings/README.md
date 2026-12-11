# Strings

Each problem folder has the approach, edge cases and my Java solution, with its lesson on YouTube.

| # | Problem | Difficulty | Pattern | One-liner |
|---|---|---|---|---|
| 01 | [Valid Anagram](01-valid-anagram/) | Easy | Frequency count array | `freq[letter - 'a']++` for `s`, `--` for `t`; every count back at `0` → anagram |
| 02 | [Valid Palindrome](02-valid-palindrome/) | Easy | Two pointers from both ends | Skip non-alphanumerics with `left`/`right`, compare lowercased; mismatch → `false`, pointers meet → `true` |
| 03 | [Longest Common Prefix](03-longest-common-prefix/) | Easy | Shrinking prefix length | `prefixLength` starts at `strs[0].length()`; for each string count `matched` leading characters (up to `prefixLength`), set `prefixLength = matched`; `0` → `""` |
| 04 | [Longest Substring Without Repeating Characters](04-longest-substring-without-repeating-characters/) | Medium | Sliding window + last-seen position | Grow with `right`; `left = max(left, lastSeen[c])` jumps past a repeat inside the window (never back); `maxLength = max(…, right − left + 1)`; then `lastSeen[c] = right + 1` |
| 05 | [Group Anagrams](05-group-anagrams/) | Medium | Hash map with a letter-count key | Count each word's letters into `freq[26]`, `key = Arrays.toString(freq)`; add the word to `groups`' list for that key; return the lists |
| 06 | [Longest Repeating Character Replacement](06-longest-repeating-character-replacement/) | Medium | Sliding window + most frequent letter | Grow with `right`, count in `freq`, `maxFreq` = top count (never lowered); `windowLength − maxFreq > k` → slide (`left++`), else `maxLength = windowLength` |
| 07 | [Longest Palindromic Substring](07-longest-palindromic-substring/) | Medium | Manacher's algorithm (the mirror inside a palindrome) | Pad with `#`; inside the rightmost palindrome (`center`, `right`), start `radius[i]` from `radius[2·center − i]` capped at `right − i`, then expand; `right` only moves right → O(n) |
| 08 | [Palindromic Substrings](08-palindromic-substrings/) | Medium | Manacher's algorithm, counting from the radii | Manacher's gives `radius[i]`, the longest palindrome on every center (letters and `#` gaps); each holds `(radius[i] + 1) / 2` palindromes on its center → sum them, O(n) |
| 09 | [String to Integer (atoi)](09-string-to-integer-atoi/) | Medium | One pass, overflow checked before each step | Skip spaces, read one sign, then `result = result * 10 + digit` until a non-digit; before each step, `result > (MAX − digit) / 10` → clamp to `MAX`/`MIN` |
| 10 | [Minimum Window Substring](10-minimum-window-substring/) | Hard | Sliding window with a need count | `need[c]` from t; grow with `right` (`matched++` only while `need[c] > 0`); while `matched == t.length()`, record and shrink from `left` (`matched--` when `need[out]` was 0) |
| 11 | [Edit Distance](11-edit-distance/) | Medium | 2D dynamic programming, kept to one row | `dp[i][j]` = fewest edits for the first `i` and `j` letters: match → `diagonal`, else `1 + min(diagonal, up, left)`; each row reads only the row above, so keep one row (save `up` before overwriting) |
