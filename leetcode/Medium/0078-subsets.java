// 78. Subsets
// https://leetcode.com/problems/subsets/
// Difficulty: Medium

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0; i<(1<<n); i++) {
            int bi = i;
            List<Integer> il = new ArrayList<>();
            for(int j=0; j<n; j++) {
                if((bi & 1) == 1) il.add(nums[j]);
                bi = bi>>1;
            }
            ans.add(il);
        }
        return ans;
    }
}
