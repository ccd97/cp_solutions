// 740. Delete and Earn
// https://leetcode.com/problems/delete-and-earn/
// Difficulty: Medium

class Solution {
    HashMap<Integer, Integer> mp = new HashMap<>();
    HashMap<Integer, Integer> dp = new HashMap<>();

    int dp(List<Integer> nums, int idx) {
        if(idx >= nums.size()) return 0;
        if(dp.containsKey(idx)) return dp.get(idx);
        int ans;
        if(idx == nums.size()-1) {
            // end ele
            ans = nums.get(idx)*mp.get(nums.get(idx));
        }
        else {
            // 0-1 but skip 1 more if diff is 1
            ans = Math.max(nums.get(idx)*mp.get(nums.get(idx)) + dp(nums, (nums.get(idx+1) - nums.get(idx) == 1 ? idx+2 : idx+1)), dp(nums, idx+1));
        }
        dp.put(idx, ans);
        return ans;
    }

    public int deleteAndEarn(int[] nums) {
        for(int i=0; i<nums.length; i++) {
            mp.merge(nums[i], 1, Integer::sum);
        }
        List<Integer> cnums = new ArrayList<>(mp.keySet());
        Collections.sort(cnums);
        return dp(cnums, 0);
    }
}
