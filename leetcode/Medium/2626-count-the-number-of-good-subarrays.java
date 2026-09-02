// 2626. Count the Number of Good Subarrays
// https://leetcode.com/problems/count-the-number-of-good-subarrays/
// Difficulty: Medium

class Solution {
    public long countGood(int[] nums, int k) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        long result = 0;

        int l = 0, p = 0;
        mp.put(nums[l], 1);
        for(int r=1; r<nums.length; r++) {
            p += mp.getOrDefault(nums[r], 0);
            mp.merge(nums[r], 1, Integer::sum);
            while(l<r) {
                if(p >= k) {
                    result += nums.length - r;
                    p -= mp.get(nums[l])-1;
                    mp.put(nums[l], mp.get(nums[l])-1);
                    l++;
                }
                else break;
            }
        }
        return result;

    }
}
