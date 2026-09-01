// 18. 4Sum
// https://leetcode.com/problems/4sum/
// Difficulty: Medium

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Set<List<Integer>> ans = new HashSet<>();
        Arrays.sort(nums);
        int n = nums.length;
        HashMap<Long, List<int[]>> mp = new HashMap<>();
        for(int i=0; i<n-1; i++) {
            for(int j=i+1; j<n; j++) {
                mp.computeIfAbsent(0l+nums[i]+nums[j], x -> new ArrayList<int[]>()).add(new int[]{i,j});
            }
        }
        for(int i=0; i<n-1; i++) {
            if(i>0 && nums[i] == nums[i-1]) continue;
            for(int j=i+1; j<n; j++) {
                if(j>i+1 && nums[j] == nums[j-1]) continue;
                long sm = 0l+target-nums[i]-nums[j];
                if(mp.containsKey(sm)) {
                    var lst = mp.get(sm);
                    for(var l : lst) {
                        if(l[0] != i && l[0] != j && l[1] != i && l[1] != j) {
                            List<Integer> quad = Arrays.asList(nums[i], nums[j], nums[l[0]], nums[l[1]]);
                            Collections.sort(quad);
                            ans.add(quad);
                        }
                    }
                }
            }
        }
        return new ArrayList<>(ans);
    }
}
