// 646. Maximum Length of Pair Chain
// https://leetcode.com/problems/maximum-length-of-pair-chain/
// Difficulty: Medium

class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a,b) -> a[1] - b[1]);
        int curr = Integer.MIN_VALUE;
        int ans = 0;

        for(var pair : pairs) {
            if(pair[0] > curr) {
                curr = pair[1];
                ans++;
            }
        }

        return ans;
    }
}
