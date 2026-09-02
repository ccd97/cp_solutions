// 805. Escape The Ghosts
// https://leetcode.com/problems/escape-the-ghosts/
// Difficulty: Medium

class Solution {
    public boolean escapeGhosts(int[][] ghosts, int[] target) {
        int gsp = Integer.MAX_VALUE;
        int usp = Math.abs(target[0]) + Math.abs(target[1]);
        for(var g: ghosts) {
            gsp = Math.min(gsp, Math.abs(target[0]-g[0]) + Math.abs(target[1]-g[1]));
        }
        return usp < gsp;
    }
}
