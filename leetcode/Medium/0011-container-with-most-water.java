// 11. Container With Most Water
// https://leetcode.com/problems/container-with-most-water/
// Difficulty: Medium

class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int p1 = 0, p2 = n-1;
        int ca, ans = 0;
        while(p1<p2) {
            if(height[p1] < height[p2]) {
                ca = height[p1] * (p2-p1);
                p1++;
            }
            else {
                ca = height[p2] * (p2-p1);
                p2--;
            }
            ans = Math.max(ans, ca);
        }
        return ans;
    }
}
