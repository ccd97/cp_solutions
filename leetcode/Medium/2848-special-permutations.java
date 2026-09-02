// 2848. Special Permutations
// https://leetcode.com/problems/special-permutations/
// Difficulty: Medium

class Solution {
    HashMap<String, Integer> dp = new HashMap<>();
    int ans = 0;
    int[] nums;

    int solve(int idx, int bit) {
        if(bit == (1<<nums.length)-1) {
            return 1;
        }
        String key = idx + "," + bit;
        if(idx != -1 && dp.containsKey(key)) {
            return dp.get(key);
        }
        int ans = 0;
        for(int i=0; i<nums.length; i++) {
            if((bit & (1<<i)) == 0) {
                if(idx == -1 || (nums[idx]%nums[i]==0) || (nums[i]%nums[idx]==0))
                    ans = (ans + solve(i, bit | (1<<i))) % 1000000007;
            }
        }
        if(idx != -1) {
            dp.put(key, ans);
        }
        return ans;
    }

    public int specialPerm(int[] _nums) {
        nums = _nums;
        return solve(-1, 0);
    }
}
