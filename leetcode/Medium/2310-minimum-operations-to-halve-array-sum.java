// 2310. Minimum Operations to Halve Array Sum
// https://leetcode.com/problems/minimum-operations-to-halve-array-sum/
// Difficulty: Medium

class Solution {
    public int halveArray(int[] nums) {
        double sum = 0.0;
        PriorityQueue<Double> pq = new PriorityQueue<Double>();
        for(var n : nums) {
            sum += n;
            pq.add(-1.0*n);
        }
        int ans = 0;
        double csum = sum;
        while(true) {
            var tp = -1.0*pq.poll();
            csum -= tp/2;
            pq.add(-1.0*tp/2);
            ans++;
            if(csum <= sum/2) return ans;
        }
    }
}
