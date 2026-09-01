// 2685. First Completely Painted Row or Column
// https://leetcode.com/problems/first-completely-painted-row-or-column/
// Difficulty: Medium

class Solution {
    public int firstCompleteIndex(int[] arr, int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int[] rows = new int[m];
        int[] cols = new int[n];
        HashMap<Integer, int[]> mp = new HashMap<>();

        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                mp.put(mat[i][j], new int[]{i,j});
            }
        }

        int result = 0;

        for(var i : arr) {
            int r = mp.get(i)[0];
            int c = mp.get(i)[1];
            rows[r]++;
            cols[c]++;
            if(rows[r] == n || cols[c] == m) break;
            result++;
        }

        return result;

    }
}
