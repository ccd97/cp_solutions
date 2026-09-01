// 863. Sum of Distances in Tree
// https://leetcode.com/problems/sum-of-distances-in-tree/
// Difficulty: Hard

class Solution {

    HashMap<Integer, List<Integer>> gph = new HashMap<>();
    HashMap<Integer, Integer> smmp = new HashMap<>();
    HashMap<Integer, Integer> nnmp = new HashMap<>();
    int ans[];
    HashSet<Integer> vis;

    int[] dfs(int curr) {
        vis.add(curr);
        var nl = gph.getOrDefault(curr, List.of());
        int sm = 0;
        int nn = 1;
        for(var nxt : nl) {
            if(!vis.contains(nxt)) {
                var dfsres = dfs(nxt);
                nn += dfsres[0];
                sm += dfsres[1] + dfsres[0];
            }
        }

        nnmp.put(curr, nn);
        smmp.put(curr, sm);
        return new int[]{nn,sm};
    }


    void dfs(int curr, int prev) {
        vis.add(curr);
        if(prev == -1) {
            ans[curr] = smmp.get(curr);
        }
        else {
            int currSubtreeNodes = nnmp.get(curr);
            int remainingNodes = nnmp.get(0) - currSubtreeNodes;
            ans[curr] = smmp.get(curr)
                    + (ans[prev] - smmp.get(curr) - currSubtreeNodes)
                    + remainingNodes;
        }
        var nl = gph.getOrDefault(curr, List.of());
        for(var nxt : nl) {
            if(!vis.contains(nxt)) {
                dfs(nxt, curr);
            }
        }
    }


    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        ans = new int[n];
        for(var e : edges) {
            gph.computeIfAbsent(e[0], x -> new ArrayList<>()).add(e[1]);
            gph.computeIfAbsent(e[1], x -> new ArrayList<>()).add(e[0]);
        }
        vis = new HashSet<>();
        dfs(0);
        vis = new HashSet<>();
        dfs(0, -1);
        return ans;
    }
}
