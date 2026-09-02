// 134. Gas Station
// https://leetcode.com/problems/gas-station/
// Difficulty: Medium

class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int[] ac = new int[gas.length];
        if(Arrays.stream(gas).sum() < Arrays.stream(cost).sum())
            return -1;
        int cm = 0, ans=0;
        for(int i=0; i<gas.length; i++) {
            ac[i] = gas[i] - cost[i];
            cm += ac[i];
            if(cm < 0) {
                cm = 0;
                ans = i+1;
            }
        }
        return ans;
    }
}
