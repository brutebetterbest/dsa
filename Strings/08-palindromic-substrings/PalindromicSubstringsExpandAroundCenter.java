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
