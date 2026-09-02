// 4180. Pythagorean Distance Nodes in a Tree
// https://leetcode.com/problems/pythagorean-distance-nodes-in-a-tree/
// Difficulty: Medium

class Solution {

    public void dfs_util(List<Integer>[] graph, int start, int dist[][], int t, boolean[] visited, int d) {
        visited[start] = true;
        dist[start][t] = d;
        for(var n : graph[start]) {
            if(!visited[n]) dfs_util(graph, n, dist, t, visited, d+1);
        }
    }

    public void dfs(List<Integer>[] graph, int start, int t, int dist[][]) {
        int n = graph.length;
        boolean[] visited = new boolean[n];
        Arrays.fill(visited, false);
        dfs_util(graph, start, dist, t, visited, 0);
    }

    public int specialNodes(int n, int[][] edges, int x, int y, int z) {
        int dist[][] = new int[n][3];
        List<Integer>[] graph = new List[n];
        for(int i=0; i<n; i++) {
            graph[i] = new ArrayList<Integer>();
        }
        for(var e : edges) {
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }
        dfs(graph, x, 0, dist);
        dfs(graph, y, 1, dist);
        dfs(graph, z, 2, dist);
        int ans = 0;
        for(var d : dist) {
            Arrays.sort(d);
            if(d[0]*d[0] + d[1]*d[1] == d[2]*d[2]) ans++;
        }
        return ans;
    }
}
