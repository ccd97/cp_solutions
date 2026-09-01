// 2838. Sum of Matrix After Queries
// https://leetcode.com/problems/sum-of-matrix-after-queries/
// Difficulty: Medium

class Solution {
    public long matrixSumQueries(int n, int[][] queries) {
        HashSet<Integer> rows = new HashSet<>();
        HashSet<Integer> cols = new HashSet<>();
        long ans = 0;
        for(int i=queries.length-1; i>=0; i--) {
            var q = queries[i];
            if(q[0] == 0) {
                if(!rows.contains(q[1])) {
                    rows.add(q[1]);
                    ans += q[2] * (n-cols.size());
                }
            }
            else {
                if(!cols.contains(q[1])) {
                    cols.add(q[1]);
                    ans += q[2] * (n-rows.size());
                }
            }
        }
        return ans;
    }
}
