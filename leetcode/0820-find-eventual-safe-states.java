// 820. Find Eventual Safe States
// https://leetcode.com/problems/find-eventual-safe-states/
// Difficulty: Medium

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] out = new int[n];
        List<List<Integer>> rgph = new ArrayList<>();
        for(int i=0; i<n; i++) rgph.add(new ArrayList<>());
        for(int i=0; i<n; i++) {
            out[i] = graph[i].length;
            for(var nn : graph[i]) {
                rgph.get(nn).add(i);
            }
        }
        List<Integer> ans = new ArrayList<>();
        while(true) {
            boolean hasZero = false;
            for(int i=0; i<n; i++) {
                if(out[i] == 0) {
                    out[i]--;
                    ans.add(i);
                    hasZero = true;
                    for(var nn : rgph.get(i)) out[nn]--;
                }
            }
            if(!hasZero) break;
        }
        Collections.sort(ans);
        return ans;
    }
}
