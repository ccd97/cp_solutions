// 744. Network Delay Time
// https://leetcode.com/problems/network-delay-time/
// Difficulty: Medium

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<int[]>[] gph = new ArrayList[n];
        boolean[] visited = new boolean[n];
        for(int i=0; i<n; i++) gph[i] = new ArrayList<>();
        for(var t : times) gph[t[0]-1].add(new int[]{t[1]-1, t[2]});
        PriorityQueue<int[]> pq = new PriorityQueue<>((e1, e2) -> {return e1[1] - e2[1];});
        int ans = 0;
        pq.add(new int[]{k-1, 0});
        while(!pq.isEmpty()) {
            var ele = pq.poll();
            if(visited[ele[0]]) continue;
            visited[ele[0]] = true;
            ans = Math.max(ans, ele[1]);
            for(var nv : gph[ele[0]]) {
                if(!visited[nv[0]]) {
                    pq.add(new int[]{nv[0], ele[1] + nv[1]});
                }
            }
        }
        for(int i=0; i<n; i++) {
            if(!visited[i]) return -1;
        }
        return ans;
    }
}
