// 1832. Minimum Operations to Make a Subsequence
// https://leetcode.com/problems/minimum-operations-to-make-a-subsequence/
// Difficulty: Hard

class Solution {
    public int minOperations(int[] target, int[] arr) {
        HashMap<Integer, Integer> tmap = new HashMap<>();
        for(int i=0; i<target.length; i++) {
            tmap.put(target[i], i);
        }
        for(int i=0; i<arr.length; i++) {
            arr[i] = tmap.getOrDefault(arr[i], -1);
        }
        List<Integer> lis = new ArrayList<>();
        for(int i=0; i<arr.length; i++) {
            if(arr[i] == -1) continue;
            if(lis.isEmpty() || arr[i] > lis.get(lis.size() - 1)) {
                lis.add(arr[i]);
                continue;
            }
            int lo = 0, hi = lis.size()-1, mid, pos=0;
            while(lo <= hi) {
                mid = lo + (hi-lo)/2;
                if(lis.get(mid) >= arr[i]) {
                    pos = mid;
                    hi = mid-1;
                }
                else {
                    lo = mid+1;
                }
            }
            lis.set(pos, arr[i]);
        }
        return target.length - lis.size();
    }
}
