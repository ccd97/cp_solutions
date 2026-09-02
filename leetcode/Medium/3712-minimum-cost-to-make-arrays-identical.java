// 3712. Minimum Cost to Make Arrays Identical
// https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/
// Difficulty: Medium

class Solution {
    public long minCost(int[] arr, int[] brr, long k) {
        int[][] arre = new int[arr.length][2];
        int[][] brre = new int[brr.length][2];
        for(int i=0; i<arr.length; i++) {
            arre[i][0] = arr[i]; brre[i][0] = brr[i]; arre[i][1] = i; brre[i][1] = i;
        }
        Arrays.sort(arre, (a,b) -> a[0] - b[0]);
        Arrays.sort(brre, (a,b) -> a[0] - b[0]);
        long ans1 = 0, ans2 = 0;
        boolean same = true;
        for(int i=0; i<arr.length; i++) {
            ans1 += Math.abs(brre[i][0] - arre[i][0]);
            if(arre[i][1] != brre[i][1]) {
                same = false;
            }
        }
        if(!same) ans1 += k;
        for(int i=0; i<arr.length; i++) {
            ans2 += Math.abs(arr[i] - brr[i]);
        }
        return Math.min(ans1, ans2);

    }
}
