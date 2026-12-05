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
