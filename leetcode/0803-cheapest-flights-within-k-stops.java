// 803. Cheapest Flights Within K Stops
// https://leetcode.com/problems/cheapest-flights-within-k-stops/
// Difficulty: Medium

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<int[]>[] graph = new List[n];
        for(int i=0; i<n; i++) graph[i] = new ArrayList<>();
        for(int i=0; i<flights.length; i++) {
            graph[flights[i][0]].add(new int[]{flights[i][1], flights[i][2]});
        }

        int[][] distance = new int[n][k+2];
        for(int[] row : distance) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((var a, var b) -> a[1] - b[1]);
        pq.add(new int[]{src, 0, 0});

        while(!pq.isEmpty()) {
            var node = pq.poll();

            if(node[0] == dst) return node[1];
            if(node[2] > k) continue;

            for(var nnode : graph[node[0]]) {
                if(nnode[1] + node[1] < distance[nnode[0]][node[2]+1]) {
                    distance[nnode[0]][node[2]+1] = nnode[1] + node[1];
                    pq.add(new int[]{nnode[0], distance[nnode[0]][node[2]+1], node[2]+1});
                }
            }
        }

        return -1;
    }
}
