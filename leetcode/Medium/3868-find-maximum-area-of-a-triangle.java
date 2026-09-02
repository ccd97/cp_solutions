// 3868. Find Maximum Area of a Triangle
// https://leetcode.com/problems/find-maximum-area-of-a-triangle/
// Difficulty: Medium

class Solution {
    public long maxArea(int[][] coords) {
        long ans = -1;
        int n = coords.length;
        HashMap<Integer, int[]> xP = new HashMap<>();
        HashMap<Integer, int[]> yP = new HashMap<>();
        int[] xC = new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE};
        int[] yC = new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE};
        for(int i=0; i<n; i++) {
            if(!xP.containsKey(coords[i][0])) xP.put(coords[i][0], new int[]{coords[i][1], coords[i][1]});
            if(!yP.containsKey(coords[i][1])) yP.put(coords[i][1], new int[]{coords[i][0], coords[i][0]});
            xP.get(coords[i][0])[0] = Math.min(xP.get(coords[i][0])[0], coords[i][1]);
            xP.get(coords[i][0])[1] = Math.max(xP.get(coords[i][0])[1], coords[i][1]);
            yP.get(coords[i][1])[0] = Math.min(yP.get(coords[i][1])[0], coords[i][0]);
            yP.get(coords[i][1])[1] = Math.max(yP.get(coords[i][1])[1], coords[i][0]);
            xC[0] = Math.min(xC[0], coords[i][0]);
            xC[1] = Math.max(xC[1], coords[i][0]);
            yC[0] = Math.min(yC[0], coords[i][1]);
            yC[1] = Math.max(yC[1], coords[i][1]);
        }
        for(var e : xP.entrySet()) {
            long base = e.getValue()[1] - e.getValue()[0];
            long height = Math.max(Math.abs(e.getKey() - xC[0]), Math.abs(e.getKey() - xC[1]));
            if(base == 0 || height == 0) continue;
            ans = Math.max(ans, base * height);
        }
        for(var e : yP.entrySet()) {
            long base = e.getValue()[1] - e.getValue()[0];
            long height = Math.max(Math.abs(e.getKey() - yC[0]), Math.abs(e.getKey() - yC[1]));
            if(base == 0 || height == 0) continue;
            ans = Math.max(ans, base * height);
        }
        return ans;
    }
}
