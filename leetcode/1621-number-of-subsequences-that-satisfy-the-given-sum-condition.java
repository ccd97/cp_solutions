// 1621. Number of Subsequences That Satisfy the Given Sum Condition
// https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/
// Difficulty: Medium

class Solution {

    int MOD = 1000000007;

    HashMap<Integer, Integer> pow2Mp = new HashMap<>();

    int pow2(int num) {
        if(num == 0) return 1;
        if(pow2Mp.containsKey(num)) return pow2Mp.get(num);
        int result;
        if(num%2 == 0) {
            result = (int)((1l*pow2(num/2)*pow2(num/2))%MOD);
        }
        else {
            result = (int)((1l*2*pow2(num-1))%MOD);
        }
        pow2Mp.put(num, result);
        return result;
    }

    public int numSubseq(int[] nums, int target) {
        Arrays.sort(nums);
        int ans  = 0;
        for(int i=0; i<nums.length; i++) {
            int mxi = i;
            int lo = i, hi = nums.length-1, mid;
            while(lo <= hi) {
                mid = lo + (hi - lo)/2;
                if(nums[mid] + nums[i] <= target) {
                    mxi = mid;
                    lo = mid+1;
                }
                else {
                    hi = mid-1;
                }
            }
            if(nums[i] + nums[mxi] <= target) {
                ans = (ans + pow2(mxi-i)) % MOD;
            }
        }
        return ans;
    }
}
