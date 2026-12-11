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
