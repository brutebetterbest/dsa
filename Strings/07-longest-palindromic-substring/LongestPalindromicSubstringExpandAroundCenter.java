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
