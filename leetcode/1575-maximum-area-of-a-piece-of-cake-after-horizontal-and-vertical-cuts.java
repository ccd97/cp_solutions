// 1575. Maximum Area of a Piece of Cake After Horizontal and Vertical Cuts
// https://leetcode.com/problems/maximum-area-of-a-piece-of-cake-after-horizontal-and-vertical-cuts/
// Difficulty: Medium

class Solution {
    public int maxArea(int h, int w, int[] horizontalCuts, int[] verticalCuts) {
        int MOD = 1000000000 + 7;
        long mh = 0, mw = 0;
        Arrays.sort(horizontalCuts);
        Arrays.sort(verticalCuts);
        long init = 0;
        for(var hc : horizontalCuts) {
            mh = Math.max(mh, hc - init);
            init = hc;
        }
        mh = Math.max(mh, h - init);
        init = 0;
        for(var vc : verticalCuts) {
            mw = Math.max(mw, vc - init);
            init = vc;
        }
        mw = Math.max(mw, w - init);
        return (int)((mh * mw) % MOD);
    }
}
