// 46. Permutations
// https://leetcode.com/problems/permutations/
// Difficulty: Medium

class Solution {

    List<List<Integer>> ans = new ArrayList<>();

    public void generate(int[] nums, HashSet<Integer> per) {
        for(var n : nums) {
            if(!per.contains(n)) {
                per.add(n);
                if(per.size() == nums.length)
                    ans.add(new ArrayList<Integer>(per));
                else
                    generate(nums, per);
                per.remove(n);
            }
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        generate(nums, new LinkedHashSet<>());
        return ans;
    }
}
