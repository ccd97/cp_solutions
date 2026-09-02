// 3634. Find Mirror Score of a String
// https://leetcode.com/problems/find-mirror-score-of-a-string/
// Difficulty: Medium

class Solution {
    public long calculateScore(String s) {
        long ans = 0;
        List<Stack<Integer>> sts = new ArrayList<>();
        for(int i=0; i<26; i++) sts.add(new Stack<Integer>());
        for(int i=0; i<s.length(); i++) {
            int cc = s.charAt(i) - 'a';
            int mc = 25 - cc;
            if(sts.get(mc).isEmpty()) {
                sts.get(cc).add(i);
            }
            else {
                ans += (i - sts.get(mc).pop());
            }
        }
        return ans;
    }
}
