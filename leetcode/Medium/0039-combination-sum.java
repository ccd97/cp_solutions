// 39. Combination Sum
// https://leetcode.com/problems/combination-sum/
// Difficulty: Medium

class Solution {

    List<List<Integer>> ans = new ArrayList<>();

    private void solve(int[] candidates, int target, int idx, ArrayList<Integer> sol) {
        if(target < 0 || idx >= candidates.length) return;
        if(target == 0) {
            ans.add(sol);
            return;
        };
        var takeLl = new ArrayList<Integer>(sol);
        takeLl.add(candidates[idx]);
        solve(candidates, target-candidates[idx], idx, takeLl);
        solve(candidates, target, idx+1, sol);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        solve(candidates, target, 0, new ArrayList<Integer>());
        return ans;
    }
}
