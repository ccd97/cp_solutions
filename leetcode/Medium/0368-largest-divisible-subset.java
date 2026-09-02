// 368. Largest Divisible Subset
// https://leetcode.com/problems/largest-divisible-subset/
// Difficulty: Medium

class Solution {

    HashMap<Integer, List<Integer>> dp = new HashMap<>();

    List<Integer> solve(int[] nums, int idx) {
        if(idx >= nums.length) return new ArrayList<>();

        if(dp.containsKey(idx)) return dp.get(idx);

        List<Integer> res = new ArrayList<>();
        res.add(nums[idx]);
        for(int i=idx+1; i<nums.length; i++) {
            if(nums[i] % nums[idx] == 0) {
                List<Integer> tmp = new ArrayList<>();
                tmp.add(nums[idx]);
                tmp.addAll(solve(nums, i));

                if(res.size() < tmp.size()) {
                    res = tmp;
                }
            }
        }

        dp.put(idx, res);
        return res;
    }

    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> posAns = new ArrayList<>();
        for(int i=0; i<nums.length; i++) {
            posAns.add(solve(nums, i));
        }
        Collections.sort(posAns, (var a, var b) -> b.size() - a.size());
        return posAns.get(0);
    }
}
