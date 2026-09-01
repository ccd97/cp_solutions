// 416. Partition Equal Subset Sum
// https://leetcode.com/problems/partition-equal-subset-sum/
// Difficulty: Medium

class Solution {

    Boolean dp[][];

    boolean solve(int[] nums, int idx, int target) {
        if(idx >= nums.length || target < 0) return false;
        if(target == 0) return true;
        if(dp[idx][target] != null) return dp[idx][target];
        dp[idx][target] = solve(nums, idx+1, target-nums[idx]) || solve(nums, idx+1, target);
        return dp[idx][target];
    }

    public boolean canPartition(int[] nums) {
        int ts = Arrays.stream(nums).sum();
        if(ts % 2 != 0) return false;
        dp = new Boolean[nums.length+1][ts/2+1];
        return solve(nums, 0, ts/2);
    }
}
