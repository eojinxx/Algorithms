class Solution {
    public int solution(int n, int[] money) {
        int k = money.length;
        int[][] dp = new int[k + 1][n + 1];
        
        for (int i = 0; i <= k; i++) {
            dp[i][0] = 1;
        }
        
        for (int i = 1; i <= k; i++) {
            for (int m = 1; m <= n; m++) {
                dp[i][m] = dp[i - 1][m];
                if (m >= money[i - 1]) {
                    dp[i][m] = (dp[i - 1][m] + dp[i][m - money[i - 1]]) % 1_000_000_007;
                }
            }
        }
        
        return dp[k][n];
    }
}