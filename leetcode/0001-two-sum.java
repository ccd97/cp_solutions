// 1. Two Sum
// https://leetcode.com/problems/two-sum/
// Difficulty: Easy

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            mp.put(nums[i], i);
        }
        for(int i=0; i<nums.length; i++) {
            int no = target-nums[i];
            if(mp.containsKey(no) && mp.get(no) != i) return new int[]{i, mp.get(no)};
        }
        return null;
    }
}
