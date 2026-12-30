import java.util.*;

class Solution {
    public int solution(int N, int[][] road, int K) {
        ArrayList<int[]>[] list = new ArrayList[N + 1];
        for (int i = 0; i <= N; i++) {
            list[i] = new ArrayList<>();
        }

        for (int[] arr : road) {
            list[arr[0]].add(new int[]{arr[1], arr[2]});
            list[arr[1]].add(new int[]{arr[0], arr[2]});
        }

        int[] dist = new int[N + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[1] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> Integer.compare(o1[1], o2[1]));
        pq.offer(new int[]{1, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int u = cur[0];

            if (dist[u] < cur[1]) continue;

            for (int[] e : list[u]) {
                int v = e[0];
                int w = e[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        int ans = 0;
        for (int i : dist) {
            if (K >= i) ans++;
        }

        return ans;
    }
}