// 2695. Find Score of an Array After Marking All Elements
// https://leetcode.com/problems/find-score-of-an-array-after-marking-all-elements/
// Difficulty: Medium

class Solution {
    public long findScore(int[] nums) {
        long ans = 0;
        HashSet<Integer> st = new HashSet<>();
        List<int[]> lst = new ArrayList<>();
        for(int i=0; i<nums.length; i++) {
            lst.add(new int[]{nums[i], i});
        }
        Collections.sort(lst, (a,b) -> (a[0]==b[0]) ? a[1]-b[1] : a[0]-b[0]);
        for(var l : lst) {
            if(!st.contains(l[1])) {
                ans += l[0];
                st.add(l[1]);
                st.add(l[1]-1);
                st.add(l[1]+1);
            }
        }
        return ans;
    }
}
