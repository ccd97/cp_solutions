// 1776. Minimum Operations to Reduce X to Zero
// https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/
// Difficulty: Medium

class Solution {
    public int minOperations(int[] nums, int x) {
        HashMap<Long, Integer> mp = new HashMap<>();
        long[] cnums = new long[nums.length+1];
        cnums[0] = 0;
        for(int i=0; i<nums.length; i++) {
            cnums[i+1] = cnums[i] + nums[i];
            mp.put(cnums[i+1], i);
        }
        if(cnums[nums.length] < x)
            return -1;
        int tans, fans = Integer.MAX_VALUE;
        for(int i=0; i<=nums.length; i++) {
            long fnd = cnums[nums.length]-x+cnums[i];
            if(mp.containsKey(fnd)) {
                tans = i+nums.length-mp.get(fnd)-1;
                fans = Math.min(fans, tans);
            }
        }
        return fans == Integer.MAX_VALUE ? -1 : fans;
    }
}

//   1 1 4 2 3
// 0 1 2 6 8 11
// 5 = a[i] + (a[n-1] - a[j]);
// 5 = a[i] + 11 - a[j];
// 11-5 = a[j] - a[i];
// 6 = a[j] - a[i];
