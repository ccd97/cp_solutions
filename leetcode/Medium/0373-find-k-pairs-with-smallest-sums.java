// 373. Find K Pairs with Smallest Sums
// https://leetcode.com/problems/find-k-pairs-with-smallest-sums/
// Difficulty: Medium

class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result = new ArrayList<>();
        PriorityQueue<int[]> queue = new PriorityQueue<>((a,b) -> nums1[a[0]] + nums2[a[1]] - nums1[b[0]] - nums2[b[1]]);
        queue.add(new int[]{0, 0});
        while(!queue.isEmpty() && result.size() < k) {
            var top = queue.poll();
            result.add(List.of(nums1[top[0]], nums2[top[1]]));
            if(top[1]+1 < nums2.length) queue.add(new int[]{top[0], top[1]+1});
            if(top[1] == 0 && top[0]+1 < nums1.length) queue.add(new int[]{top[0]+1, top[1]});
        }
        return result;
    }
}
