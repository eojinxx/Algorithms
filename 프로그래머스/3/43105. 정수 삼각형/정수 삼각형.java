import java.util.*;

class Solution {
    public int solution(int[][] triangle) {
        int n = triangle.length;
        int[][] D = new int[n][triangle[n - 1].length];
        D[0][0] = triangle[0][0];
        
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < triangle[i].length; j++) {
                if (j == 0) {
                    D[i][j] = triangle[i][j] + D[i - 1][j];
                } else if (i == j) {
                    D[i][j] = triangle[i][j] + D[i - 1][j - 1];
                } else {
                    D[i][j] = triangle[i][j] + Math.max(D[i - 1][j - 1], D[i - 1][j]);    
                }
            }
        }
        
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < triangle[n - 1].length; i++) {
            ans = Math.max(ans, D[n - 1][i]);
        }
        
        return ans;
    }
}