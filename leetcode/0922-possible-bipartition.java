// 922. Possible Bipartition
// https://leetcode.com/problems/possible-bipartition/
// Difficulty: Medium

class Solution {
    int[] color;

    public boolean dfs(List<List<Integer>> gph, int curr, int c) {
        color[curr] = c;
        int nc = (c==1)?2:1;
        for(var nn : gph.get(curr)) {
            if(color[nn] == 0 && !dfs(gph, nn, nc)) return false;
            else if(color[nn] != nc) return false;
        }
        return true;
    }

    public boolean possibleBipartition(int n, int[][] dislikes) {
        color = new int[n];
        List<List<Integer>> gph = new ArrayList<>();
        for(int i=0; i<n; i++) gph.add(new ArrayList<>());
        for(var e : dislikes) {
            gph.get(e[0]-1).add(e[1]-1);
            gph.get(e[1]-1).add(e[0]-1);
        }
        for(int i=0; i<n; i++) {
            if(color[i] == 0 && !dfs(gph, i, 1)) return false;
        }
        return true;
    }
}
