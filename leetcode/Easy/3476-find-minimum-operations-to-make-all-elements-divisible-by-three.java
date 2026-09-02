// 3476. Find Minimum Operations to Make All Elements Divisible by Three
// https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/
// Difficulty: Easy

class Solution {
    public int minimumOperations(int[] nums) {
        int ans = 0;
        for(var n : nums) {
            ans += Math.min(1, n%3);
        }
        return ans;
    }
}
