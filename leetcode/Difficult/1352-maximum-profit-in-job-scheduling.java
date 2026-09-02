// 1352. Maximum Profit in Job Scheduling
// https://leetcode.com/problems/maximum-profit-in-job-scheduling/
// Difficulty: Hard

class Solution {
    List<int[]> jobs = new ArrayList<>();

    public int nextIdx(int end) {
        int lo = 0, hi = jobs.size()-1, mid;
        int nextIdx = hi + 1;
        while(lo <= hi) {
            mid = lo + (hi - lo) / 2;
            if(jobs.get(mid)[0] >= end) {
                nextIdx = mid;
                hi = mid - 1;
            }
            else {
                lo = mid + 1;
            }
        }
        return nextIdx;
    }

    int dp[];

    public int solve(int idx) {
        if(idx >= jobs.size()) return 0;

        if(dp[idx] != -1) return dp[idx];

        //take
        int op1 = jobs.get(idx)[2] + solve(nextIdx(jobs.get(idx)[1]));

        //not-take
        int op2 = solve(idx+1);

        dp[idx] = Math.max(op1, op2);
        return dp[idx];
    }

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        dp = new int[startTime.length];
        Arrays.fill(dp, -1);

        for(int i=0; i<startTime.length; i++) {
            jobs.add(new int[] {startTime[i], endTime[i], profit[i]});
        }
        Collections.sort(jobs, (a,b) -> a[0] - b[0]);
        return solve(0);
    }
}
