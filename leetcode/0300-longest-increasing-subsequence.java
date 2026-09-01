// 300. Longest Increasing Subsequence
// https://leetcode.com/problems/longest-increasing-subsequence/
// Difficulty: Medium

class Solution {
    public int lengthOfLIS(int[] arr) {
        List<Integer> lis = new ArrayList<>();
        lis.add(arr[0]);

        for(int i=1; i<arr.length; i++) {
            if(arr[i] > lis.get(lis.size()-1)) {
                lis.add(arr[i]);
            }
            else {
                int ip = Collections.binarySearch(lis, arr[i]);
                if(ip < 0) {
                    lis.set(-ip-1, arr[i]);
                }
            }
        }

        return lis.size();
    }
}
