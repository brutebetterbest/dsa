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
