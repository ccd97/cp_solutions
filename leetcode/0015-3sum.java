// 15. 3Sum
// https://leetcode.com/problems/3sum/
// Difficulty: Medium

class Solution {
    public List<List<Integer>> threeSum(int[] numbers) {
        Arrays.sort(numbers);
        List<Integer> nums = new ArrayList<>();
        for(int i=0; i<numbers.length; i++) {
            if(i>=3 && numbers[i] == numbers[i-1] && numbers[i-1] == numbers[i-2] && numbers[i-2] == numbers[i-3]) {
                continue;
            }
            nums.add(numbers[i]);
        }
        System.out.println(nums);
        HashMap<Integer, List<Integer>> mp = new HashMap<>();
        HashSet<Pair<Integer, Integer>> st = new HashSet<>();
        for(int i=0; i<nums.size(); i++) {
            if(mp.containsKey(nums.get(i))) mp.get(nums.get(i)).add(i);
            else mp.put(nums.get(i), new ArrayList(Arrays.asList(i)));
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0; i<nums.size(); i++) {
            for(int j=i+1; j<nums.size(); j++) {
                if(mp.containsKey(-nums.get(i)-nums.get(j))) {
                    for(var idx :  mp.get(-nums.get(i)-nums.get(j))) {
                        if(idx > j && !st.contains(new Pair(nums.get(i), nums.get(j)))) {
                            st.add(new Pair(nums.get(i), nums.get(j)));
                            ans.add(List.of(nums.get(i), nums.get(j),nums.get(idx)));
                        }
                    }
                }
            }
        }
        return ans;
    }
}
