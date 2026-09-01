// 984. Most Stones Removed with Same Row or Column
// https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/
// Difficulty: Medium

class Solution {

    HashSet<Integer> visited = new HashSet<>();

    public void dfs(List<List<Integer>> gph, int curr) {
        visited.add(curr);
        for(var nn : gph.get(curr)) {
            if(!visited.contains(nn)) dfs(gph, nn);
        }
    }

    public int removeStones(int[][] stones) {
        int n = stones.length;
        List<List<Integer>> gph = new ArrayList<>();
        for(int i=0; i<n;i ++) gph.add(new ArrayList<>());
        for(int i=0; i<n; i++) {
            for(int j=i+1; j<n; j++) {
                if(stones[i][0] == stones[j][0] || stones[i][1] == stones[j][1]) {
                    gph.get(i).add(j);
                    gph.get(j).add(i);
                }
            }
        }
        int noOfComponents = 0;
        for(int i=0; i<n; i++) {
            if(!visited.contains(i)) {
                noOfComponents++;
                dfs(gph, i);
            }
        }
        return n-noOfComponents;
    }
}
