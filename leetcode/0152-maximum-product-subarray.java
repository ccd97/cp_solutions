// 152. Maximum Product Subarray
// https://leetcode.com/problems/maximum-product-subarray/
// Difficulty: Medium

class Solution {

    public int mx(int[] nums, int i, int j) {
        if(i>j || j>=nums.length) return Integer.MIN_VALUE;
        if(i==j) return nums[i];
        int fn = -1, ln = -1, nc = 0, tp = 1, fnp = 1, lnp = 1;
        for(int idx=i; idx<=j; idx++) {
            if(nums[idx] < 0) {
                if(fn == -1) fn = idx;
                ln = idx;
                nc++;
            }
            tp *= nums[idx];
        }
        for(int idx=fn+1; idx<=j; idx++) {
            lnp *= nums[idx];
        }
        for(int idx=i; idx<ln; idx++) {
            fnp *= nums[idx];
        }
        if(nc % 2 == 0) {
            return tp;
        }
        else {
            return Math.max(lnp, fnp);
        }
    }

    public int maxProduct(int[] nums) {
        int ans = Integer.MIN_VALUE;
        int st = 0, zc = 0;
        for(int i=0; i<nums.length; i++) {
            if(nums[i] == 0) {
                ans = Math.max(ans, mx(nums, st, i-1));
                st = i+1;
                zc++;
            }
        }
        ans = Math.max(ans, mx(nums, st, nums.length-1));
        if(ans < 0 && zc > 0) return 0;
        else return ans;
    }
}
