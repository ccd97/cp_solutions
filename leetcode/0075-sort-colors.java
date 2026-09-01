// 75. Sort Colors
// https://leetcode.com/problems/sort-colors/
// Difficulty: Medium

class Solution {
    public void sortColors(int[] nums) {
        int[] count = new int[3];
        for(var n : nums) {
            count[n]++;
        }
        int i = 0, p = 0;
        while(i<nums.length) {
            while(count[p] == 0) p++;
            nums[i] = p;
            count[p]--;
            i++;
        }
    }
}
