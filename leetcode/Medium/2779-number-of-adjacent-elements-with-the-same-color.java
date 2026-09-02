// 2779. Number of Adjacent Elements With the Same Color
// https://leetcode.com/problems/number-of-adjacent-elements-with-the-same-color/
// Difficulty: Medium

class Solution {
    public int[] colorTheArray(int n, int[][] queries) {
        int[] colors = new int[n+2];
        int[] op = new int[queries.length];
        int ans = 0;
        int i=0;
        for(var q : queries) {
            if(colors[q[0]+1] == colors[q[0]+2] && colors[q[0]+1] != 0) ans--;
            if(colors[q[0]+1] == colors[q[0]] && colors[q[0]+1] != 0) ans--;
            if(q[1] == colors[q[0]+2]) ans++;
            if(q[1] == colors[q[0]]) ans++;
            colors[q[0]+1] = q[1];
            op[i] = ans;
            i++;
        }
        return op;
    }
}
