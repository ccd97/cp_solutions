// 1206. Corporate Flight Bookings
// https://leetcode.com/problems/corporate-flight-bookings/
// Difficulty: Medium

class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] sweep = new int[n+1];
        int[] result = new int[n];
        Arrays.fill(sweep, 0);

        for(var b : bookings) {
            sweep[b[0]-1] += b[2];
            sweep[b[1]] -= b[2];
        }

        int curr = 0;
        for(int i=0; i<n; i++) {
            curr += sweep[i];
            result[i] = curr;
        }

        return result;
    }
}
