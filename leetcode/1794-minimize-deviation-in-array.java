// 1794. Minimize Deviation in Array
// https://leetcode.com/problems/minimize-deviation-in-array/
// Difficulty: Hard

class Solution {
    public int minimumDeviation(int[] nums) {
        int ans = Integer.MAX_VALUE;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);
        int smallest = Integer.MAX_VALUE;
        for(int i=0; i<nums.length; i++) {
            if(nums[i] % 2 == 1) nums[i] *= 2;
            smallest = Math.min(smallest, nums[i]);
            pq.add(nums[i]);
        }
        while(true) {
            ans = Math.min(ans, pq.peek() - smallest);
            if(pq.peek() % 2 != 0) break;
            smallest = Math.min(smallest, pq.peek()/2);
            pq.add(pq.poll()/2);

        }
        return ans;
    }
}
/*
1234
2264 2
6422 2 6 4
4322 2 4 2
3222 2 3 1

10 4 6
10 6 4 4 10 6
6 5 4 4 6 2
5 4 3 3 5 2

*/
