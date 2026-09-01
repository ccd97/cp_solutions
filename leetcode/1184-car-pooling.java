// 1184. Car Pooling
// https://leetcode.com/problems/car-pooling/
// Difficulty: Medium

class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int sz = 0;
        for(int i=0; i<trips.length; i++) {
            sz = Math.max(sz, trips[i][2]);
        }
        int[] change = new int[sz+1];
        for(int i=0; i<trips.length; i++) {
            change[trips[i][1]] -= trips[i][0];
            change[trips[i][2]] += trips[i][0];
        }
        int curr = capacity;
        for(int i=0; i<=sz; i++) {
            curr += change[i];
            if(curr < 0) return false;
        }
        return true;
    }
}
