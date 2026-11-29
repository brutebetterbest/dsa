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
