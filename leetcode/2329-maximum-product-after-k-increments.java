// 2329. Maximum Product After K Increments
// https://leetcode.com/problems/maximum-product-after-k-increments/
// Difficulty: Medium

class Solution {
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(var n: nums) {
            pq.add(n);
        }
        for(int i=0; i<k; i++) {
            pq.add(pq.poll()+1);
        }
        long ans = 1;
        while(!pq.isEmpty()) {
            ans = (ans * pq.poll()) % 1000000007;
        }
        return (int)ans;
    }
}
