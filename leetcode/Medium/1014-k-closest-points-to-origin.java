// 1014. K Closest Points to Origin
// https://leetcode.com/problems/k-closest-points-to-origin/
// Difficulty: Medium

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        Arrays.sort(points, (p1, p2) -> {
            return p1[0] * p1[0] + p1[1] * p1[1] > p2[0] * p2[0] + p2[1] * p2[1] ? 1 : -1;
        });
        return Arrays.copyOfRange(points, 0, k);
    }
}
