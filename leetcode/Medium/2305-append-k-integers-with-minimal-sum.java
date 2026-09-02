// 2305. Append K Integers With Minimal Sum
// https://leetcode.com/problems/append-k-integers-with-minimal-sum/
// Difficulty: Medium

class Solution {
    public long minimalKSum(int[] nums, int k) {
        Arrays.sort(nums);
        long ans = 1l*k*(k+1)/2;
        long currNo = k;
        for(int i=0; i<nums.length; i++) {
            if(i>0 && nums[i]==nums[i-1])
                continue;
            if(nums[i] <= currNo) {
                currNo++;
                ans+=currNo;
                ans-=nums[i];
            }
            else break;
        }
        return ans;
    }
}
