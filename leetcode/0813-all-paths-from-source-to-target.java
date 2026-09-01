// 813. All Paths From Source to Target
// https://leetcode.com/problems/all-paths-from-source-to-target/
// Difficulty: Medium

class Solution {

    List<Integer> path = new ArrayList<>();
    List<List<Integer>> ans = new ArrayList<>();

    public boolean dfs(int[][] graph, int start, int target) {
        path.add(start);
        if(start == target) return true;
        boolean suc = false;
        for(var i : graph[start]) {
            if(dfs(graph, i, target)) {
                ans.add(new ArrayList<>(path));
            }
            path.remove(path.size()-1);
        }
        return suc;
    }

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int n = graph.length;
        dfs(graph, 0, n-1);
        return ans;
    }
}
