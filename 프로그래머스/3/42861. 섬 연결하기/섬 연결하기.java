import java.util.*;

class Solution {
    private static int[] unf;
    
    public int solution(int n, int[][] costs) {
        int ans = 0;
        int edges = 0;
        Arrays.sort(costs, (o1, o2) -> Integer.compare(o1[2], o2[2]));
        unf = new int[n];
        for (int i = 0; i < n; i++) {
            unf[i] = i;
        }
        
        for (int[] edge : costs) {
            if (find(edge[0]) != find(edge[1])) {
                ans += edge[2];
                union(edge[0], edge[1]);
                edges++;
            }
            
            if (edges == n - 1) break;
        }
        return ans;
    }
    
    int find(int x) {
        if (x == unf[x]) return x;
        else return unf[x] = find(unf[x]);
    }
    
    void union(int x, int y) {
        int a = find(x);
        int b = find(y);
        if (a != b) unf[a] = b;
    }
}