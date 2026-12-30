import java.util.*;

class Solution {
    private int[] unf;
    
    static class Edge implements Comparable<Edge> {
        int s, d, w;
        
        Edge(int s, int d, int w) {
            this.s = s;
            this.d = d;
            this.w = w;
        }
        
        @Override 
        public int compareTo(Edge e) {
            return this.w - e.w;
        }
    }
    
    public int solution(int n, int[][] costs) {
        unf = new int[n];
        ArrayList<Edge> list = new ArrayList<>();
        int ans = 0;
        
        for (int i = 0; i < n; i++) {
            unf[i] = i;
        }
        
        for (int i = 0; i < costs.length; i++) {
            list.add(new Edge(costs[i][0], costs[i][1], costs[i][2]));
        }
        
        Collections.sort(list);
        
        int cnt = 0;
        for (Edge cur : list) {
            if (find(cur.s) != find(cur.d)) {
                ans += cur.w;
                union(cur.s, cur.d);
                cnt++;
            }
            
            if (cnt == n - 1) break;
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