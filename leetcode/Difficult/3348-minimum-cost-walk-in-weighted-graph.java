// 3348. Minimum Cost Walk in Weighted Graph
// https://leetcode.com/problems/minimum-cost-walk-in-weighted-graph/
// Difficulty: Hard

class Solution {

    int[] groups;
    int[] totalWalk;

    void dfs(int curr, int group, List<Pair<Integer, Integer>>[] graph) {
        if(groups[curr] != -1) return;
        groups[curr] = group;
        for(var ep : graph[curr]) {
            totalWalk[group] &= ep.getValue();
            dfs(ep.getKey(), group, graph);
        }
    }

    public int[] minimumCost(int n, int[][] edges, int[][] query) {
        groups = new int[n];
        totalWalk = new int[n];
        Arrays.fill(groups, -1);
        Arrays.fill(totalWalk, ~0);

        List<Pair<Integer, Integer>>[] graph = new ArrayList[n];
        for(int i=0; i<n; i++)
            graph[i] = new ArrayList<>();
        for(int i=0; i<edges.length; i++) {
            graph[edges[i][0]].add(new Pair(edges[i][1], edges[i][2]));
            graph[edges[i][1]].add(new Pair(edges[i][0], edges[i][2]));
        }

        int groupNo = 0;
        for(int i=0; i<n; i++)
            if(groups[i] == -1)
                dfs(i, groupNo++, graph);

        int[] result = new int[query.length];
        for(int i=0; i<query.length; i++) {
            if(groups[query[i][0]] == groups[query[i][1]])
                result[i] = totalWalk[groups[query[i][0]]];
            else
                result[i] = -1;
        }

        return result;

    }
}
