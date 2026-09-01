// 4171. Rotate Non Negative Elements
// https://leetcode.com/problems/rotate-non-negative-elements/
// Difficulty: Medium

class Solution {
    public int[] rotateElements(int[] nums, int k) {
        List<Integer> posi = new ArrayList<>();
        for(var n : nums) {
            if(n >= 0) posi.add(n);
        }
        int pn = posi.size();
        int cnt = 0;
        for(int i=0; i<nums.length; i++) {
            if(nums[i] >= 0) {
                nums[i] = posi.get((cnt + k) % pn);
                cnt++;
            }
        }
        return nums;
    }
}
